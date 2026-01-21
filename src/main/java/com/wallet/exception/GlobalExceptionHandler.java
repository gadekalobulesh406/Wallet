package com.wallet.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handle(RuntimeException ex) {

        if (ex.getMessage().contains("Wallet")) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "WALLET_NOT_FOUND"));
        }

        if (ex.getMessage().contains("Insufficient")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "INSUFFICIENT_FUNDS"));
        }

        return ResponseEntity.badRequest()
                .body(Map.of("error", "BAD_REQUEST"));
    }
}
