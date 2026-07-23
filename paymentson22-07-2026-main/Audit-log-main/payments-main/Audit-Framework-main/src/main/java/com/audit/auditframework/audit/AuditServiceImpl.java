package com.audit.auditframework.audit;

import com.audit.auditframework.entity.AuditLog;
import com.audit.auditframework.repository.AuditRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditServiceImpl implements AuditService {

    @Autowired
    private AuditRepository auditRepository;

    @Override
    public AuditLog saveAudit(AuditLog auditLog) {
        return auditRepository.save(auditLog);
    }

    @Override
    public List<AuditLog> getAllAudits() {
        return auditRepository.findAll();
    }

    @Override
    public List<AuditLog> getAuditByCorrelationId(String correlationId) {
        return auditRepository.findByCorrelationId(correlationId);
    }

    @Override
    public List<AuditLog> getAuditByUsername(String username) {
        return auditRepository.findByUsername(username);
    }

    @Override
    public List<AuditLog> getFailedTransactions() {
        return auditRepository.findByStatus("FAILED");
    }

}
