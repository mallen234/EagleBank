package com.marcus.submission.application.application.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateBankAccountRequest {
    
    @NotNull
    private String name;
    
    @NotNull
    @Pattern(regexp = "personal")
    private String accountType;
}