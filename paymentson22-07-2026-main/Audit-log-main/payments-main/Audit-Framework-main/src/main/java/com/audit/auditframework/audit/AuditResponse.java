package com.audit.auditframework.audit;

import lombok.Data;

@Data
public class AuditResponse {

    private String correlationId;

    private String traceId;

    private String status;

    private Long executionTime;

}