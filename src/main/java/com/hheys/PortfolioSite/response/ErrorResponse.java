package com.hheys.PortfolioSite.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class ErrorResponse extends ResponseEntity<Object> {

    private final String message;
    private final HttpStatus status;

    public ErrorResponse(HttpStatus status, String message) {
        super(status);
        this.message = message;
        this.status = status;
    }

    @Override
    public Object getBody() {
        Map<String,Object> body = new HashMap<>();
        body.put("timestamp", Instant.now());
        body.put("status", status);
        body.put("value", status.value());
        body.put("message", message);
        return body;
    }
}
