package com.marcus.submission.application.application.Exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class UserNotFoundException extends Exception{

    private final HttpStatus httpStatus;


    public UserNotFoundException(String s) {
        super(s);
        httpStatus = null;
    }
}
