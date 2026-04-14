package com.thomas.creditsystem.common;

import lombok.Getter;

import java.util.List;
@Getter
public class BusinessException extends RuntimeException {
    private final List<String> errors;

    public BusinessException(String message) {
        super(message);
        this.errors = null;
    }

    public BusinessException(List<String> errors) {
        super("Validation errors");
        this.errors = errors;
    }
    /* public List<String> getErrors() {
        return errors;
    }*/
}
