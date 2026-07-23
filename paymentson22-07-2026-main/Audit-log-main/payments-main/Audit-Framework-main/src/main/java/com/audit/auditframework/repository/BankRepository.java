package com.audit.auditframework.repository;

import com.audit.auditframework.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface BankRepository extends JpaRepository<Bank, Long> {

Optional<Bank> findByBankNameAndBranchNameAndIfscCode(
        String bankName,
        String branchName,
        String ifscCode);
}