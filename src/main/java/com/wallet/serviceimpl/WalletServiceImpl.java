package com.wallet.serviceimpl;


import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.wallet.dto.OperationType;
import com.wallet.dto.WalletRequest;
import com.wallet.entity.Wallet;
import com.wallet.repository.WalletRepository;
import com.wallet.service.IWalletService;

@Service
public class WalletServiceImpl implements IWalletService {

    private final WalletRepository walletRepository;

    public WalletServiceImpl(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }
    @Override
    @Transactional
    public void processWallet(WalletRequest request) {

        Wallet wallet = walletRepository.findByIdForUpdate(request.getWalletId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        if (request.getOperationType() == OperationType.WITHDRAW) {

            if (wallet.getBalance().compareTo(request.getAmount()) < 0) {
                throw new RuntimeException("Insufficient funds");
            }

            wallet.setBalance(wallet.getBalance().subtract(request.getAmount()));

        } else if (request.getOperationType() == OperationType.DEPOSIT) {

            wallet.setBalance(wallet.getBalance().add(request.getAmount()));
        }
    }

    @Override
    @Transactional(readOnly = true)
    public BigDecimal getBalance(UUID walletId) {

        return walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"))
                .getBalance();
    }
}

