package com.hheys.PortfolioSite.handlers.exceptions;

import org.springframework.http.HttpStatus;

public class NotFoundException extends HTTPException {
  public NotFoundException(String message) {
    super(message, HttpStatus.NOT_FOUND);
  }
}
