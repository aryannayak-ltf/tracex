package com.audit.auditframework.mapper;

import com.audit.auditframework.dto.UserResponse;
import com.audit.auditframework.entity.User;


public class UserMapper {


    private UserMapper() {
    }


    public static UserResponse toResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .mobileNumber(user.getMobileNumber())
                .bankName(user.getBankName())
                .upiId(user.getUpiId())
                .build();

    }

}