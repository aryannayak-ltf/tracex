package com.audit.auditframework.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuditResponse {

    private String correlationId;

    private String traceId;

    private String apiName;

    private String status;

    private Long executionTime;

    private String timestamp;

}