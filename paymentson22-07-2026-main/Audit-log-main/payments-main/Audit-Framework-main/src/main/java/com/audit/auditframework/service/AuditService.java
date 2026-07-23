package com.audit.auditframework.service;

import com.audit.auditframework.entity.AuditLog;
import com.audit.auditframework.repository.AuditRepository;

import lombok.RequiredArgsConstructor;
import com.audit.auditframework.exception.AuditException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;

    public List<AuditLog> getAllAudits() {

       List<AuditLog> logs = auditRepository.findAll();

if (logs.isEmpty()) {
    throw new AuditException("No audit logs found.");
}

return logs;

    }

    public List<AuditLog> getAuditByCorrelationId(String correlationId) {

       List<AuditLog> logs =
auditRepository.findByCorrelationId(correlationId);

if (logs.isEmpty()) {
    throw new AuditException(
        "No audit logs found for correlation id.");
}

return logs;
    }

    public List<AuditLog> getAuditByUsername(String username) {

List<AuditLog> logs =
auditRepository.findByUsername(username);

if (logs.isEmpty()) {
    throw new AuditException(
        "No audit logs found for username.");
}

return logs;
    }

    public List<AuditLog> getFailedTransactions() {

List<AuditLog> logs =
auditRepository.findByStatus("FAILED");

if (logs.isEmpty()) {
    throw new AuditException(
        "No failed transactions found.");
}

return logs;
    }

}