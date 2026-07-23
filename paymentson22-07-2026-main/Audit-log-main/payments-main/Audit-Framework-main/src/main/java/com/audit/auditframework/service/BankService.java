package com.audit.auditframework.service;

import com.audit.auditframework.dto.BankRequest;
import com.audit.auditframework.entity.Bank;
import com.audit.auditframework.exception.ResourceNotFoundException;
import com.audit.auditframework.repository.BankRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BankService {

    private final BankRepository bankRepository;

    public List<Bank> getBanks() {

        return bankRepository.findAll();

    }

    public String linkAccount(BankRequest request) {

     Bank bank = bankRepository
    .findByBankNameAndBranchNameAndIfscCode(
            request.getBankName(),
            request.getBranchName(),
            request.getIfscCode())
    .orElseThrow(() ->
            new ResourceNotFoundException("Bank not found."));
    return "Bank Account Linked Successfully";
    }
}