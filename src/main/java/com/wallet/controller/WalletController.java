package com.wallet.controller;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.WalletRequest;
import com.wallet.service.IWalletService;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final IWalletService service;

    public WalletController(IWalletService service) {
        this.service = service;
    }

    @PostMapping("/wallet")
    public ResponseEntity<Void> update(@RequestBody WalletRequest request) {
        service.processWallet(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/wallets/{id}")
    public ResponseEntity<BigDecimal> getBalance(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getBalance(id));
    }
}

