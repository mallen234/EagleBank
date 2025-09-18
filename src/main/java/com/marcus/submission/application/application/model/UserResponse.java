package com.marcus.submission.application.application.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    
    @NotNull
    @Pattern(regexp = "^usr-[A-Za-z0-9]+$")
    private String id;
    
    @NotNull
    private String name;
    
    @NotNull
    @Valid
    private Address address;
    
    @NotNull
    @Pattern(regexp = "^\\+[1-9]\\d{1,14}$")
    private String phoneNumber;
    
    @NotNull
    @Email
    private String email;
    
    @NotNull
    private LocalDateTime createdTimestamp;
    
    @NotNull
    private LocalDateTime updatedTimestamp;
}