package com.marcus.submission.application.application.transformer;

import com.marcus.submission.application.application.model.Address;
import com.marcus.submission.application.application.model.CreateUserRequest;
import com.marcus.submission.application.application.model.UpdateUserRequest;
import com.marcus.submission.application.application.model.UserResponse;
import com.marcus.submission.application.application.repository.entity.UserEntity;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class UserTransformer {

    public UserTransformer(){}

    public UserEntity CreateUserRequestToUserEntity(CreateUserRequest createUserRequest) {
        UserEntity userEntity = new UserEntity();
        LocalDateTime now = LocalDateTime.now();
        
        userEntity.setName(createUserRequest.getName());
        userEntity.setPhoneNumber(createUserRequest.getPhoneNumber());
        userEntity.setEmail(createUserRequest.getEmail());
        userEntity.setCreatedTimestamp(now);
        userEntity.setUpdatedTimestamp(now);
        
        if (createUserRequest.getAddress() != null) {
            userEntity.setAddressLine1(createUserRequest.getAddress().getLine1());
            userEntity.setAddressTown(createUserRequest.getAddress().getTown());
            userEntity.setAddressCounty(createUserRequest.getAddress().getCounty());
            userEntity.setAddressPostcode(createUserRequest.getAddress().getPostcode());

            if (createUserRequest.getAddress().getLine2() != null) {
                userEntity.setAddressLine2(createUserRequest.getAddress().getLine2());
            }
            if (createUserRequest.getAddress().getLine3() != null) {
                userEntity.setAddressLine3(createUserRequest.getAddress().getLine3());
            }
        }
        
        return userEntity;
    }
    
    public UserResponse UserEntityToUserResponse(UserEntity userEntity) {
        UserResponse userResponse = new UserResponse();
        
        userResponse.setId(userEntity.getId().toString());
        userResponse.setName(userEntity.getName());
        userResponse.setPhoneNumber(userEntity.getPhoneNumber());
        userResponse.setEmail(userEntity.getEmail());
        userResponse.setCreatedTimestamp(userEntity.getCreatedTimestamp());
        userResponse.setUpdatedTimestamp(userEntity.getUpdatedTimestamp());
        
        Address address = new Address();
        address.setLine1(userEntity.getAddressLine1());
        address.setTown(userEntity.getAddressTown());
        address.setCounty(userEntity.getAddressCounty());
        address.setPostcode(userEntity.getAddressPostcode());
        userResponse.setAddress(address);

        if (userEntity.getAddressLine2() != null) {
            address.setLine2(userEntity.getAddressLine2());
        }
        if (userEntity.getAddressLine2() != null) {
            address.setLine3(userEntity.getAddressLine3());
        }
        
        return userResponse;
    }

    public UserEntity updateUserEntityFromUpdateRequest(UserEntity existingEntity, UpdateUserRequest updateRequest) {
        existingEntity.setUpdatedTimestamp(LocalDateTime.now());
        
        if (updateRequest.getName() != null) existingEntity.setName(updateRequest.getName());
        if (updateRequest.getPhoneNumber() != null) existingEntity.setPhoneNumber(updateRequest.getPhoneNumber());
        if (updateRequest.getEmail() != null) existingEntity.setEmail(updateRequest.getEmail());
        
        if (updateRequest.getAddress() != null) {
            Address addr = updateRequest.getAddress();
            if (addr.getLine1() != null) existingEntity.setAddressLine1(addr.getLine1());
            if (addr.getLine2() != null) existingEntity.setAddressLine2(addr.getLine2());
            if (addr.getLine3() != null) existingEntity.setAddressLine3(addr.getLine3());
            if (addr.getTown() != null) existingEntity.setAddressTown(addr.getTown());
            if (addr.getCounty() != null) existingEntity.setAddressCounty(addr.getCounty());
            if (addr.getPostcode() != null) existingEntity.setAddressPostcode(addr.getPostcode());
        }
        
        return existingEntity;
    }
}
