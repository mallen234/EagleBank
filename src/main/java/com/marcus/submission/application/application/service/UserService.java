package com.marcus.submission.application.application.service;

import com.marcus.submission.application.application.Exception.UserNotFoundException;
import com.marcus.submission.application.application.Exception.UserHasBankAccountException;
import com.marcus.submission.application.application.model.CreateUserRequest;
import com.marcus.submission.application.application.model.UpdateUserRequest;
import com.marcus.submission.application.application.model.UserResponse;
import com.marcus.submission.application.application.repository.entity.BankAccountEntity;
import com.marcus.submission.application.application.repository.entity.UserEntity;
import com.marcus.submission.application.application.repository.UserRepository;
import com.marcus.submission.application.application.repository.BankAccountRepository;
import com.marcus.submission.application.application.transformer.UserTransformer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;
    private UserTransformer userTransformer;
    private BankAccountRepository bankAccountRepository;

    public UserService(UserRepository userRepository, UserTransformer userTransformer,
                       BankAccountRepository bankAccountRepository) {
        this.userRepository = userRepository;
        this.userTransformer = userTransformer;
        this.bankAccountRepository = bankAccountRepository;
    }

    public UserResponse createUser(CreateUserRequest user) {
        UserEntity userEntity = userTransformer.CreateUserRequestToUserEntity(user);
        UserEntity savedEntity = userRepository.saveAndFlush(userEntity);
        return userTransformer.UserEntityToUserResponse(savedEntity);
    }

    public UserResponse updateUser(Long userId, UpdateUserRequest updateUserRequest) throws UserNotFoundException {
        UserEntity existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        UserEntity updatedEntity = userTransformer.updateUserEntityFromUpdateRequest(existingUser, updateUserRequest);
        UserEntity savedEntity = userRepository.saveAndFlush(updatedEntity);
        return userTransformer.UserEntityToUserResponse(savedEntity);
    }

    public void deleteUser(Long userId) throws UserNotFoundException, UserHasBankAccountException {
        UserEntity existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        if (userHasBankAccounts(userId)) {
            throw new UserHasBankAccountException("A user cannot be deleted when they are associated with a bank account");
        }
        
        userRepository.delete(existingUser);
    }

    private boolean userHasBankAccounts(Long userId) {
        List<BankAccountEntity> bankAccounts = bankAccountRepository.findByUserId(userId);
        return bankAccounts != null && !bankAccounts.isEmpty();
    }
}
