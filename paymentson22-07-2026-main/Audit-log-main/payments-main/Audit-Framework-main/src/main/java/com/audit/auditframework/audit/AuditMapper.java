package com.audit.auditframework.audit;

import com.audit.auditframework.entity.AuditLog;

public class AuditMapper {

    public static AuditResponse mapToResponse(AuditLog auditLog) {

        AuditResponse response = new AuditResponse();

        response.setCorrelationId(auditLog.getCorrelationId());
        response.setTraceId(auditLog.getTraceId());
        response.setStatus(auditLog.getStatus());
        response.setExecutionTime(auditLog.getExecutionTime());

        return response;
    }

}