package com.marcus.submission.application.application.model;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateBankAccountRequest {
    
    private String name;
    
    @Pattern(regexp = "personal")
    private String accountType;
}