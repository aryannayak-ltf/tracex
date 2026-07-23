package com.audit.auditframework.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String correlationId;


    private String traceId;


    private String username;


    private String serviceName;


    private String apiName;

    private String module;

    private String action;

    private String customerId;

    private String uri;


    private String httpMethod;


    @Column(columnDefinition = "TEXT")
    private String requestBody;


   @Column(columnDefinition = "TEXT")
    private String responseBody;


    private Integer statusCode;


    private String status;


    private Long executionTime;


    private String ipAddress;


    @Column(length = 3000)
    private String exceptionMessage;


    private String userAgent;


    private LocalDateTime timestamp;

}