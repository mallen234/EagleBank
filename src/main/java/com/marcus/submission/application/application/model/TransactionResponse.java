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
public class TransactionResponse {
    
    @NotNull
    @Pattern(regexp = "^tan-[A-Za-z0-9]+$")
    private String id;
    
    @NotNull
    @DecimalMin("0.00")
    @DecimalMax("10000.00")
    private Double amount;
    
    @NotNull
    @Pattern(regexp = "GBP")
    private String currency;
    
    @NotNull
    @Pattern(regexp = "deposit|withdrawal")
    private String type;
    
    private String reference;
    
    @Pattern(regexp = "^usr-[A-Za-z0-9]+$")
    private String userId;
    
    @NotNull
    private LocalDateTime createdTimestamp;
}