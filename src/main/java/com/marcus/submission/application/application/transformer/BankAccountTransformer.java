package com.marcus.submission.application.application.transformer;

import com.marcus.submission.application.application.model.CreateBankAccountRequest;
import com.marcus.submission.application.application.model.UpdateBankAccountRequest;
import com.marcus.submission.application.application.model.BankAccountResponse;
import com.marcus.submission.application.application.repository.entity.BankAccountEntity;
import com.marcus.submission.application.application.repository.entity.UserEntity;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class BankAccountTransformer {

    public BankAccountTransformer() {}

    public BankAccountEntity CreateBankAccountRequestToBankAccountEntity(CreateBankAccountRequest createRequest, UserEntity user) {
        BankAccountEntity entity = new BankAccountEntity();
        LocalDateTime now = LocalDateTime.now();
        
        entity.setName(createRequest.getName());
        entity.setAccountType(createRequest.getAccountType());
        entity.setAccountNumber(generateAccountNumber());
        entity.setSortCode("10-10-10");
        entity.setBalance(0.00);
        entity.setCurrency("GBP");
        entity.setCreatedTimestamp(now);
        entity.setUpdatedTimestamp(now);
        entity.setUser(user);
        
        return entity;
    }
    
    public BankAccountResponse BankAccountEntityToBankAccountResponse(BankAccountEntity entity) {
        BankAccountResponse response = new BankAccountResponse();
        
        response.setAccountNumber(entity.getAccountNumber());
        response.setSortCode(entity.getSortCode());
        response.setName(entity.getName());
        response.setAccountType(entity.getAccountType());
        response.setBalance(entity.getBalance());
        response.setCurrency(entity.getCurrency());
        response.setCreatedTimestamp(entity.getCreatedTimestamp());
        response.setUpdatedTimestamp(entity.getUpdatedTimestamp());
        
        return response;
    }
    
    public BankAccountEntity updateBankAccountEntity(BankAccountEntity entity, UpdateBankAccountRequest updateRequest) {
        if (updateRequest.getName() != null) {
            entity.setName(updateRequest.getName());
        }
        if (updateRequest.getAccountType() != null) {
            entity.setAccountType(updateRequest.getAccountType());
        }
        entity.setUpdatedTimestamp(LocalDateTime.now());
        return entity;
    }
    
    private String generateAccountNumber() {
        return "01123456";
    }
}