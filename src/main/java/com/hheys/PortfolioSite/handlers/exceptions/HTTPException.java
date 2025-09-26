package com.hheys.PortfolioSite.handlers.exceptions;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Setter
@Getter
public class HTTPException extends RuntimeException {
    private HttpStatus httpStatus;

    public HTTPException(String message, HttpStatus statusCode) {
        super(message);
        setHttpStatus(statusCode);
    }
}
