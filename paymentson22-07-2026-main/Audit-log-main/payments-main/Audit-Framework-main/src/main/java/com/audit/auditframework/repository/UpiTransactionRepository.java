package com.audit.auditframework.repository;

import com.audit.auditframework.entity.UpiTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

@Repository
public interface UpiTransactionRepository
        extends JpaRepository<UpiTransaction, Long> {

    Optional<UpiTransaction> findByTransactionId(String transactionId);

    List<UpiTransaction> findByStatus(String status);

    List<UpiTransaction> findBySenderVpa(String senderVpa);

    List<UpiTransaction> findByReceiverVpa(String receiverVpa);

    List<UpiTransaction> findBySenderVpaOrReceiverVpa(
            String senderVpa,
            String receiverVpa);

    List<UpiTransaction> findByTransactionTimeBetween(
            LocalDateTime start,
            LocalDateTime end);

}