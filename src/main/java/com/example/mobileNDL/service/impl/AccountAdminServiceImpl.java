package com.example.mobileNDL.service.impl;

import com.example.mobileNDL.model.response.UserDTO;
import com.example.mobileNDL.repository.entity.UserEntity;
import com.example.mobileNDL.service.AccountAdminService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class AccountAdminServiceImpl implements AccountAdminService {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public List<UserDTO> pagination(Long page, Long size) {
        StringBuilder sql = new StringBuilder("select id,email,name,avatar,phone from user ");
        sql.append("where 1=1 ");
        Long skip = (page-1)*size;
        sql.append("limit "+ size+ " offset  "+skip) ;
        Query query = entityManager.createNativeQuery(sql.toString(),UserDTO.class);
         return query.getResultList();
    }
}
