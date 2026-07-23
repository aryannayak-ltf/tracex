package com.audit.auditframework.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

@Data
public class UpiTransactionRequest {

   @NotBlank
private String senderVpa;

@NotBlank
private String receiverVpa;

@NotNull
@Positive
private BigDecimal amount;

}