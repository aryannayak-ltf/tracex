package com.audit.auditframework.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "upi_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpiTransaction {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(
        unique = true,
        nullable = false
    )
    private String transactionId;


    @Column(nullable = false)
    private String senderVpa;


    @Column(nullable = false)
    private String receiverVpa;


    @Column(nullable = false)
    private BigDecimal amount;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;


    private String remarks;


    private String bankReferenceNumber;


    private LocalDateTime transactionTime;

}