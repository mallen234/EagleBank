package com.marcus.submission.application.application.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BadRequestErrorResponse {
    
    @NotNull
    private String message;
    
    @NotNull
    private List<ErrorDetail> details;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ErrorDetail {
        
        @NotNull
        private String field;
        
        @NotNull
        private String message;
        
        @NotNull
        private String type;
    }
}