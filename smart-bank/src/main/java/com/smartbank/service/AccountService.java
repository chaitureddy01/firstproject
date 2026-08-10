package com.smartbank.service;

import java.time.LocalDate;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.smartbank.dto.AccountResponse;
import com.smartbank.dto.CreateAccountRequest;
import com.smartbank.dto.DepositRequest;
import com.smartbank.dto.DepositResponse;
import com.smartbank.dto.WithdrawRequest;
import com.smartbank.dto.WithdrawResponse;
import com.smartbank.entity.Account;
import com.smartbank.entity.User;
import com.smartbank.exception.AccountNotFoundException;
import com.smartbank.exception.InsufficientBalanceException;
import com.smartbank.exception.UserNotFoundException;
import com.smartbank.repository.AccountRepository;
import com.smartbank.repository.UserRepository;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountService(AccountRepository accountRepository,
                          UserRepository userRepository) {

        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    // Create Bank Account
    public AccountResponse createAccount(CreateAccountRequest request,
                                         String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found with email: " + email));

        Account account = new Account();

        account.setAccountNumber(generateAccountNumber());
        account.setAccountType(request.getAccountType().toUpperCase());
        account.setBalance(0.0);
        account.setStatus("ACTIVE");
        account.setCreatedDate(LocalDate.now());
        account.setUser(user);

        Account savedAccount = accountRepository.save(account);

        return mapToResponse(savedAccount);
    }

    // View My Account
    public AccountResponse getMyAccount(String email) {

        Account account = accountRepository
                .findFirstByUserEmail(email)
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found for user: " + email));

        return mapToResponse(account);
    }

    // Deposit Money
    public DepositResponse depositMoney(DepositRequest request) {

        Account account = accountRepository
                .findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found: "
                                        + request.getAccountNumber()));

        if (!"ACTIVE".equalsIgnoreCase(account.getStatus())) {

            throw new AccountNotFoundException(
                    "Account is not active: "
                            + request.getAccountNumber());
        }

        account.setBalance(
                account.getBalance() + request.getAmount());

        accountRepository.save(account);

        return new DepositResponse(
                "Amount deposited successfully",
                account.getAccountNumber(),
                account.getBalance());
    }

    // Withdraw Money
    public WithdrawResponse withdrawMoney(WithdrawRequest request) {

        Account account = accountRepository
                .findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() ->
                        new AccountNotFoundException(
                                "Account not found: "
                                        + request.getAccountNumber()));

        if (!"ACTIVE".equalsIgnoreCase(account.getStatus())) {

            throw new AccountNotFoundException(
                    "Account is not active: "
                            + request.getAccountNumber());
        }

        if (request.getAmount() > account.getBalance()) {

            throw new InsufficientBalanceException(
                    "Insufficient balance. Available balance: "
                            + account.getBalance());
        }

        account.setBalance(
                account.getBalance() - request.getAmount());

        accountRepository.save(account);

        return new WithdrawResponse(
                "Amount withdrawn successfully",
                account.getAccountNumber(),
                account.getBalance());
    }

    // Convert Account Entity to AccountResponse
    private AccountResponse mapToResponse(Account account) {

        AccountResponse response = new AccountResponse();

        response.setAccountNumber(account.getAccountNumber());
        response.setAccountType(account.getAccountType());
        response.setBalance(account.getBalance());
        response.setStatus(account.getStatus());

        return response;
    }

    // Generate Account Number
    private String generateAccountNumber() {

        Random random = new Random();

        return "SB" +
                (100000000 + random.nextInt(900000000));
    }
}