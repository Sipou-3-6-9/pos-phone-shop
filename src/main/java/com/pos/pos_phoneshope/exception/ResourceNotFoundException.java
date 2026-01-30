package com.pos.pos_phoneshope.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ApiException {

    public ResourceNotFoundException(String resourceName, Integer id) {
        String text = String.format("%s with id = %d not found", resourceName, id);
        super(HttpStatus.NOT_FOUND, text);
    }
}
