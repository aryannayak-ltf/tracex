package com.audit.auditframework.repository;

import com.audit.auditframework.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByCorrelationId(String correlationId);

    List<AuditLog> findByTraceId(String traceId);

    List<AuditLog> findByUsername(String username);

    List<AuditLog> findByStatus(String status);

    List<AuditLog> findByStatusCode(Integer statusCode);

    List<AuditLog> findByApiName(String apiName);

    List<AuditLog> findByServiceName(String serviceName);

    List<AuditLog> findByTimestampBetween(
            LocalDateTime start,
            LocalDateTime end);

}