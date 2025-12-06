package com.digital.wallet.service;

import com.digital.wallet.model.Account;
import com.digital.wallet.model.Transaction;
import java.util.List;

public interface IBalance {
    public List<Transaction> getStatement(String userId);

    public List<Account> getOverview();

}
