package com.audit.auditframework.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.audit.auditframework.annotation.Auditable; // 1. Import Slf4j
import com.audit.auditframework.audit.AuditService;
import com.audit.auditframework.dto.ApiResponse;
import com.audit.auditframework.util.ResponseUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j // 2. Add this annotation
@RestController
@RequestMapping("/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @GetMapping
    @Auditable(
        module = "AUDIT",
        action = "VIEW_ALL"
    )
    public ResponseEntity<ApiResponse<?>> getAllAudits() {
        
        // 3. Add a log statement here to test MDC!
        log.info("Executing getAllAudits endpoint. MDC should be populated now.");

        return ResponseEntity.ok(
                ResponseUtil.success(
                        auditService.getAllAudits(),
                        "Audit Logs Fetched Successfully"));
    }

    @Auditable(
        module = "AUDIT",
        action = "VIEW_BY_CORRELATION_ID"
    )
    @GetMapping("/correlation/{correlationId}")
    public ResponseEntity<ApiResponse<?>> getAuditByCorrelationId(
            @PathVariable String correlationId) {

        log.info("Fetching audit for correlationId: {}", correlationId);

        return ResponseEntity.ok(
                ResponseUtil.success(
                        auditService.getAuditByCorrelationId(correlationId),
                        "Audit fetched successfully"));
    }

    @Auditable(
        module = "AUDIT",
        action = "VIEW_BY_USERNAME"
    )
    @GetMapping("/user/{username}")
    public ResponseEntity<ApiResponse<?>> getAuditByUsername(
            @PathVariable String username) {

        log.info("Fetching audit for username: {}", username);

        return ResponseEntity.ok(
                ResponseUtil.success(
                        auditService.getAuditByUsername(username),
                        "User Audit Logs"));
    }

    @Auditable(
        module = "AUDIT",
        action = "VIEW_FAILED_TRANSACTIONS"
    )
    @GetMapping("/failed-transactions")
    public ResponseEntity<ApiResponse<?>> getFailedTransactions() {
        
        log.info("Fetching failed transactions.");

        return ResponseEntity.ok(
                ResponseUtil.success(
                        auditService.getFailedTransactions(),
                        "Failed Transactions"));
    }
}