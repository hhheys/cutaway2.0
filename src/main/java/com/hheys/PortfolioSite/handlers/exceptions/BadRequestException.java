package com.hheys.PortfolioSite.handlers.exceptions;

import org.springframework.http.HttpStatus;

public class BadRequestException extends HTTPException {
    public BadRequestException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
