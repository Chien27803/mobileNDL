package com.example.mobileNDL.service;

import com.example.mobileNDL.model.response.UserDTO;
import com.example.mobileNDL.repository.entity.UserEntity;

import java.util.List;

public interface AccountAdminService {
    List<UserDTO> pagination(Long page, Long size);
}
