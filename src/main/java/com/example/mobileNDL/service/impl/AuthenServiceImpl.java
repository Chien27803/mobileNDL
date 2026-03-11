package com.example.mobileNDL.service.impl;

import com.example.mobileNDL.model.response.AuthenResponse;
import com.example.mobileNDL.model.response.LoginResponse;
import com.example.mobileNDL.repository.AccessTokenRepository;
import com.example.mobileNDL.repository.RefreshTokenRepository;
import com.example.mobileNDL.repository.UserRepository;
import com.example.mobileNDL.repository.entity.AccessToken;
import com.example.mobileNDL.repository.entity.RefreshToken;
import com.example.mobileNDL.repository.entity.RoleEntity;
import com.example.mobileNDL.repository.entity.UserEntity;
import com.example.mobileNDL.security.JwtTokenProvider;
import com.example.mobileNDL.service.AuthenService;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j

public class AuthenServiceImpl implements AuthenService {
    @Value("${jwt_secret}")
    private String JWT_SECRET;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AccessTokenRepository accessTokenRepository;
    private final RefreshTokenRepository refreshTokenRepository;


//
public SignedJWT verifyToken(String access_token, boolean isRefresh) throws Exception {
    // 1. Giải mã token và xác minh chữ ký
    JWSVerifier verifier = new MACVerifier(JWT_SECRET.getBytes());
    SignedJWT signedJWT = SignedJWT.parse(access_token);

    // 2. Kiểm tra thời gian hết hạn (Logic cũ của bạn)
    Date expiryTime = (isRefresh)
            ? new Date(signedJWT.getJWTClaimsSet().getIssueTime()
            .toInstant().plus(86400L, ChronoUnit.SECONDS).toEpochMilli())
            : signedJWT.getJWTClaimsSet().getExpirationTime();

    boolean verified = signedJWT.verify(verifier);

    if (!(verified && expiryTime.after(new Date()))) {
        throw new Exception("Access token hết hạn hoặc không hợp lệ");
    }

    // 3. BƯỚC QUAN TRỌNG NHẤT: Kiểm tra Whitelist trong Redis
    // Lấy JTI từ payload của token
    String jti = signedJWT.getJWTClaimsSet().getJWTID();

    if (!isRefresh) {
        // Nếu là Access Token (isRefresh = false), bắt buộc phải có trong Redis
        if (!accessTokenRepository.existsById(jti)) {
            log.warn("Cảnh báo: Token có JTI [{}] đã bị thu hồi hoặc không tồn tại trong Redis!", jti);
            throw new Exception("Token đã bị vô hiệu hóa (người dùng đã logout)");
        }
    } else {
        // Nếu là Refresh Token, kiểm tra trong repository tương ứng
        // Lưu ý: Nếu Linh lưu ID của RefreshToken là nguyên chuỗi token thì dùng access_token
        if (!refreshTokenRepository.existsById(access_token)) {
            throw new Exception("Refresh Token không hợp lệ hoặc đã bị thu hồi");
        }
    }

    return signedJWT;
}

    @Override
    public LoginResponse login(String username, String password) {

        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Sai mật khẩu");
        }
        List<String> roles = user.getRoles()
                .stream()
                .map(RoleEntity::getCode)
                .toList();
        String accessTokenId = UUID.randomUUID().toString();

        String accessToken = jwtTokenProvider.generateAccessToken(user.getUsername(), roles, accessTokenId);
        String refreshToken = jwtTokenProvider.generateRefreshToken(user.getUsername(),roles);

        // 1. Lưu Access Token ID vào Redis (Sống 1 giờ)
        accessTokenRepository.save(AccessToken.builder()
                .id(accessTokenId)
                .username(user.getUsername())
                .build());

        RefreshToken redisToken = RefreshToken.builder()
                .id(refreshToken) // Key chính là chuỗi token
                .username(user.getUsername())  // Lưu thêm email để sau này dễ tìm kiếm
                .build();
        refreshTokenRepository.save(redisToken);

        AuthenResponse authenResponse = AuthenResponse.builder()
                .access_token(accessToken)
                .username(user.getUsername())
                .avatar(user.getAvatar())
                .valid(true)
                .roles(roles)
                .build();

        return LoginResponse.builder()
                .authenResponse(authenResponse)
                .refreshToken(refreshToken)
                .build();
    }

    @Override
    public void logout(String accessToken, String refreshToken) {
        try {
            // 1. Thu hồi Access Token bằng cách xóa JTI trong Redis
            SignedJWT signedJWT = verifyToken(accessToken, false);
            String jti = signedJWT.getJWTClaimsSet().getJWTID();

            accessTokenRepository.deleteById(jti);
            // Sau lệnh này, key "access_token:ID" trên Redis sẽ biến mất

            // 2. Thu hồi Refresh Token
            // Vì bạn đang lưu ID của RefreshToken là nguyên chuỗi Token nên xóa trực tiếp
            refreshTokenRepository.deleteById(refreshToken);
            log.info("logout successful");
            // Sau lệnh này, key "refresh_token:CHUOI_TOKEN" trên Redis sẽ biến mất

        } catch (Exception e) {
            // Nếu token đã hết hạn hoặc sai, ta có thể bỏ qua vì Redis cũng đã tự xóa theo TTL
            log.error("Lỗi khi logout hoặc token đã hết hạn: {}", e.getMessage());
        }
    }

    @Override
    public AuthenResponse refreshToken(String refreshToken) {
        try {
            // 1. Verify toàn diện (Chữ ký, Hạn dùng, Redis)
            SignedJWT signedJWT = verifyToken(refreshToken, true);

            // 2. Lấy thông tin từ token cũ để cấp token mới
            String username = signedJWT.getJWTClaimsSet().getSubject();
            List<String> roles = signedJWT.getJWTClaimsSet().getStringListClaim("scope");

            // 3. Tạo JTI mới cho Access Token mới (Bắt buộc vì bạn dùng Whitelist JTI)
            String newAccessTokenId = UUID.randomUUID().toString();
            String newAccessToken = jwtTokenProvider.generateAccessToken(username, roles, newAccessTokenId);

            // 4. Lưu JTI mới vào Redis để Access Token mới có hiệu lực
            accessTokenRepository.save(AccessToken.builder()
                    .id(newAccessTokenId)
                    .username(username)
                    .build());

            return AuthenResponse.builder()
                    .access_token(newAccessToken)
                    .username(username)
                    .roles(roles)
                    .valid(true)
                    .build();

        } catch (Exception e) {
            log.error("Refresh token thất bại: {}", e.getMessage());
            throw new RuntimeException("Phiên làm việc hết hạn, vui lòng đăng nhập lại.");
        }
    }
}
