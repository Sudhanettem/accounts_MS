package com.ntm.accounts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String fieldName, String fieldId, String message){
        super(String.format("%s does not find with provided %s and %s",fieldId,fieldName,message));
    }
}
