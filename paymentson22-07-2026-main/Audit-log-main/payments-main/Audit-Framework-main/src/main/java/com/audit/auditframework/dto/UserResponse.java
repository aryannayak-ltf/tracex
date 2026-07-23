package com.audit.auditframework.dto;
import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;

    private String username;

    private String email;

    private String mobileNumber;

    private String bankName;

    private String upiId;

    private BigDecimal balance;

}