package com.marcus.submission.application.application.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    
    @NotNull
    private String line1;
    
    private String line2;
    
    private String line3;
    
    @NotNull
    private String town;
    
    @NotNull
    private String county;
    
    @NotNull
    private String postcode;
}