package com.audit.auditframework.service;

import com.audit.auditframework.dto.UpiTransactionRequest;
import com.audit.auditframework.entity.UpiTransaction;
import com.audit.auditframework.exception.InvalidUpiIdException;
import com.audit.auditframework.exception.TransactionNotFoundException;
import com.audit.auditframework.repository.UpiTransactionRepository;
import com.audit.auditframework.entity.TransactionStatus;
import lombok.RequiredArgsConstructor;


import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpiService {

    private final UpiTransactionRepository transactionRepository;

    public String validateVPA(String vpa) {

        if (vpa == null || !vpa.contains("@")) {

            throw new InvalidUpiIdException("Invalid UPI ID.");


        }

        return "VPA Validated Successfully";
    }

    public String sendMoney(UpiTransactionRequest request) {

        UpiTransaction transaction = UpiTransaction.builder()
                .transactionId(UUID.randomUUID().toString())
                .senderVpa(request.getSenderVpa())
                .receiverVpa(request.getReceiverVpa())
                .amount(request.getAmount())
                .status(TransactionStatus.SUCCESS)
                .transactionTime(LocalDateTime.now())
                .build();

        transactionRepository.save(transaction);

        return "Money Sent Successfully";
    }

    public String requestMoney(UpiTransactionRequest request) {

        return "Money Request Sent Successfully";
    }

    public List<UpiTransaction> transactionHistory(String senderVpa) {

      List<UpiTransaction> transactions =
        transactionRepository.findBySenderVpa(senderVpa);

     if (transactions.isEmpty()) {
      throw new TransactionNotFoundException(
            "No transactions found.");
    }
   return transactions;
    }

}