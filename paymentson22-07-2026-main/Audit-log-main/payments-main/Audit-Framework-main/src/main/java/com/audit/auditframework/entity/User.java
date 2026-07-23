package com.audit.auditframework.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   @Column(nullable = false, unique = true)
private String username;

@Column(nullable = false, unique = true)
private String email;

@Column(nullable = false)
private String password;

@Column(unique = true)
private String mobileNumber;

@Column(unique = true)
private String accountNumber;

private String bankName;

@Column(unique = true)
private String upiId;

private Boolean active;

private LocalDateTime createdAt;

private LocalDateTime updatedAt;

@Column(name = "balance", precision = 15, scale = 2)
private BigDecimal balance = BigDecimal.ZERO; // Default to 0.00
}