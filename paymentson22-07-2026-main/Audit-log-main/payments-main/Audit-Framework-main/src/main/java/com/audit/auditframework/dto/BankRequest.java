package com.audit.auditframework.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class BankRequest {

@NotBlank
private String bankName;

@NotBlank
private String branchName;

@NotBlank
@Pattern(
regexp="^[A-Z]{4}0[A-Z0-9]{6}$",
message="Invalid IFSC Code")
private String ifscCode;
}