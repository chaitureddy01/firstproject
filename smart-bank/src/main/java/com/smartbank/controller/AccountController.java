package com.smartbank.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartbank.dto.AccountResponse;
import com.smartbank.dto.CreateAccountRequest;
import com.smartbank.dto.DepositRequest;
import com.smartbank.dto.DepositResponse;
import com.smartbank.dto.WithdrawRequest;
import com.smartbank.dto.WithdrawResponse;
import com.smartbank.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
@Validated
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Create Bank Account
    @PostMapping("/create")
    public ResponseEntity<AccountResponse> createAccount(
            @Valid @RequestBody CreateAccountRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        AccountResponse response =
                accountService.createAccount(request, email);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // View My Account
    @GetMapping("/my-account")
    public ResponseEntity<AccountResponse> getMyAccount(
            Authentication authentication) {

        String email = authentication.getName();

        AccountResponse response =
                accountService.getMyAccount(email);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/deposit")
    public ResponseEntity<DepositResponse> depositMoney(
            @Valid @RequestBody DepositRequest request) {

        DepositResponse response = accountService.depositMoney(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/withdraw")
    public ResponseEntity<WithdrawResponse> withdrawMoney(
            @Valid @RequestBody WithdrawRequest request) {

        WithdrawResponse response =
                accountService.withdrawMoney(request);

        return ResponseEntity.ok(response);
    }
}