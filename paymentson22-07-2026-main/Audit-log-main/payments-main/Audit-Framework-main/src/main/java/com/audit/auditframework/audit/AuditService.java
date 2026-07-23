package com.audit.auditframework.audit;


import java.util.List;

import com.audit.auditframework.entity.AuditLog;

public interface AuditService {

    AuditLog saveAudit(AuditLog auditLog);

    List<AuditLog> getAllAudits();

    List<AuditLog> getAuditByCorrelationId(String correlationId);

    List<AuditLog> getAuditByUsername(String username);

    List<AuditLog> getFailedTransactions();

}