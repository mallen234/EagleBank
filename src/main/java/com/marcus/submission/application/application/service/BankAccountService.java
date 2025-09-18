package com.marcus.submission.application.application.service;

import com.marcus.submission.application.application.Exception.UserNotFoundException;
import com.marcus.submission.application.application.model.CreateBankAccountRequest;
import com.marcus.submission.application.application.model.BankAccountResponse;
import com.marcus.submission.application.application.repository.entity.BankAccountEntity;
import com.marcus.submission.application.application.repository.entity.UserEntity;
import com.marcus.submission.application.application.repository.BankAccountRepository;
import com.marcus.submission.application.application.repository.UserRepository;
import com.marcus.submission.application.application.transformer.BankAccountTransformer;
import org.springframework.stereotype.Service;

@Service
public class BankAccountService {

    private BankAccountRepository bankAccountRepository;
    private UserRepository userRepository;
    private BankAccountTransformer bankAccountTransformer;

    public BankAccountService(BankAccountRepository bankAccountRepository, 
                             UserRepository userRepository,
                             BankAccountTransformer bankAccountTransformer) {
        this.bankAccountRepository = bankAccountRepository;
        this.userRepository = userRepository;
        this.bankAccountTransformer = bankAccountTransformer;
    }

    public BankAccountResponse createBankAccount(Long userId, CreateBankAccountRequest request) throws UserNotFoundException {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        BankAccountEntity bankAccountEntity = bankAccountTransformer.CreateBankAccountRequestToBankAccountEntity(request, user);
        BankAccountEntity savedEntity = bankAccountRepository.saveAndFlush(bankAccountEntity);
        return bankAccountTransformer.BankAccountEntityToBankAccountResponse(savedEntity);
    }


}