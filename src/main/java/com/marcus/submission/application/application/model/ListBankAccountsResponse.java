package com.marcus.submission.application.application.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListBankAccountsResponse {
    
    @NotNull
    private List<BankAccountResponse> accounts;
}