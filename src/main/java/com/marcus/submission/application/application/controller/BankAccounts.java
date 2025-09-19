package com.marcus.submission.application.application.controller;

import com.marcus.submission.application.application.Exception.UserForiddenException;
import com.marcus.submission.application.application.Exception.UserNotFoundException;
import com.marcus.submission.application.application.Exception.BankAccountNotFoundException;
import com.marcus.submission.application.application.model.CreateBankAccountRequest;
import com.marcus.submission.application.application.model.UpdateBankAccountRequest;
import com.marcus.submission.application.application.model.BankAccountResponse;
import com.marcus.submission.application.application.model.BadRequestErrorResponse;
import com.marcus.submission.application.application.service.BankAccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/v1/accounts")
public class BankAccounts {

    private final Logger logger = LoggerFactory.getLogger(BankAccounts.class);
    private final BankAccountService bankAccountService;

    public BankAccounts(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @PostMapping
    public ResponseEntity<?> createBankAccount(@RequestParam("userId") long userId,
                                              @Valid @RequestBody CreateBankAccountRequest request,
                                              BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            BadRequestErrorResponse errorResponse = new BadRequestErrorResponse();
            errorResponse.setMessage("Required data missing");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        try {
            BankAccountResponse bankAccountResponse = bankAccountService.createBankAccount(userId, request);
            return ResponseEntity.ok().body(bankAccountResponse);

        } catch (UserNotFoundException e) {
            logger.debug("unknown user id {}", userId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        } catch (Exception e) {
            logger.error("Something went wrong trying to create a bank account");
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<?> fetchBankAccount(@PathVariable Long accountId,
                                              @RequestParam("userId") Long userId) {
        try {
            BankAccountResponse bankAccountResponse = bankAccountService.fetchBankAccount(accountId, userId);
            return ResponseEntity.ok().body(bankAccountResponse);

        } catch (BankAccountNotFoundException e) {
            logger.debug("Bank account not found with id {}", accountId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bank account not found");
        } catch (UserForiddenException e) {
            logger.debug("User forbidden to access bank account");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("User forbidden to access bank account");
        } catch (Exception e) {
            logger.error("Something went wrong trying to fetch bank account");
            return ResponseEntity.internalServerError().build();
        }
    }

    @PatchMapping("/{accountId}")
    public ResponseEntity<?> updateBankAccount(@PathVariable Long accountId,
                                             @RequestParam("userId") Long userId,
                                             @Valid @RequestBody UpdateBankAccountRequest request,
                                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            BadRequestErrorResponse errorResponse = new BadRequestErrorResponse();
            errorResponse.setMessage("Required data missing");
            return ResponseEntity.badRequest().body(errorResponse);
        }

        try {
            BankAccountResponse bankAccountResponse = bankAccountService.updateBankAccount(accountId, userId, request);
            return ResponseEntity.ok().body(bankAccountResponse);

        } catch (BankAccountNotFoundException e) {
            logger.debug("Bank account not found with id {}", accountId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Bank account not found");
        } catch (UserForiddenException e) {
            logger.debug("User forbidden to access bank account");
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("User forbidden to access bank account");
        } catch (Exception e) {
            logger.error("Something went wrong trying to update bank account");
            return ResponseEntity.internalServerError().build();
        }
    }
}