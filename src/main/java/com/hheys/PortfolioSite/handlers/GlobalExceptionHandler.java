package com.hheys.PortfolioSite.handlers;

import com.hheys.PortfolioSite.response.ErrorResponse;
import com.hheys.PortfolioSite.handlers.exceptions.HTTPException;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Order()
public class GlobalExceptionHandler {
    @ExceptionHandler
    public ErrorResponse handler(HTTPException e){
        return new ErrorResponse(e.getHttpStatus(), e.getMessage());
    }
}
