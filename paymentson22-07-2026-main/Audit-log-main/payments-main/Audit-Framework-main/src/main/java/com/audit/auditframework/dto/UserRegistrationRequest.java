package com.audit.auditframework.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import jakarta.validation.constraints.Pattern;
@Data
public class UserRegistrationRequest {

   @NotBlank(message = "Username is required")
@Size(min = 3, max = 30)
private String username;

@NotBlank(message = "Email is required")
@Email(message = "Invalid Email")
private String email;

@NotBlank(message = "Password is required")
@Size(min = 8, max = 20)
private String password;

@NotBlank
@Pattern(regexp="^[0-9]{10}$",
message="Mobile number should contain exactly 10 digits")
private String mobileNumber;

@NotBlank
private String accountNumber;

@NotBlank
private String bankName;

@NotBlank
private String upiId;

}