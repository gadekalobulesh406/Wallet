package com.wallet.service;


import java.math.BigDecimal;
import java.util.UUID;

import com.wallet.dto.WalletRequest;


public interface IWalletService {

    void processWallet(WalletRequest request);

    BigDecimal getBalance(UUID walletId);
}

