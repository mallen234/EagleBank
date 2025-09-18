package com.marcus.submission.application.application.model;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankAccountResponse {
    
    @NotNull
    @Pattern(regexp = "^01\\d{6}$")
    private String accountNumber;
    
    @NotNull
    @Pattern(regexp = "10-10-10")
    private String sortCode;
    
    @NotNull
    private String name;
    
    @NotNull
    @Pattern(regexp = "personal")
    private String accountType;
    
    @NotNull
    @DecimalMin("0.00")
    @DecimalMax("10000.00")
    private Double balance;
    
    @NotNull
    @Pattern(regexp = "GBP")
    private String currency;
    
    @NotNull
    private LocalDateTime createdTimestamp;
    
    @NotNull
    private LocalDateTime updatedTimestamp;
}