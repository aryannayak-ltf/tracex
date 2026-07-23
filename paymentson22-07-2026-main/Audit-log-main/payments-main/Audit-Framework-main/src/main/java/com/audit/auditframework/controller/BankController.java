package com.audit.auditframework.controller;

import com.audit.auditframework.annotation.Auditable;
import com.audit.auditframework.dto.ApiResponse;
import com.audit.auditframework.dto.BankRequest;
import com.audit.auditframework.service.BankService;
import com.audit.auditframework.util.ResponseUtil;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/banks")
@RequiredArgsConstructor
public class BankController {

    private final BankService bankService;

    @GetMapping
    @Auditable(
        module = "BANK",
        action = "GET_BANKS"
    )
    public ResponseEntity<ApiResponse<?>> getBanks() {

        return ResponseEntity.ok(
                ResponseUtil.success(
                        bankService.getBanks(),
                        "Banks fetched successfully"));
    }

    @PostMapping("/link-account")
    @Auditable(
        module = "BANK",
        action = "LINK_ACCOUNT"
  )
    public ResponseEntity<ApiResponse<String>> linkAccount(
            @Valid @RequestBody BankRequest request) {

        String response = bankService.linkAccount(request);

        return ResponseEntity.ok(
                ResponseUtil.success(
                        response,
                        "Bank Account Linked Successfully"));
    }

}