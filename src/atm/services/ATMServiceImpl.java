package atm.services;

import atm.core.ATM;
import atm.domain.ATMState;
import atm.domain.Account;
import atm.domain.BankNote;

import java.util.Map;

public class ATMServiceImpl implements ATMService {

    private final ATM atm;
    private Account currentAccount;

    public ATMServiceImpl(ATM atm) {
        this.atm = atm;
    }

    public void setCurrentAccount(Account account) {
        this.currentAccount = account;
    }

    @Override
    public boolean withdraw(Map<BankNote, Integer> banknotes) {
        if (currentAccount == null) {
            return false;
        }

        ATMState state = atm.getState();
        int totalAmount = 0;

        for (Map.Entry<BankNote, Integer> entry : banknotes.entrySet()) {
            totalAmount += entry.getKey().getValue() * entry.getValue();

            if (state.getBanknotes().getOrDefault(entry.getKey(), 0) < entry.getValue()) {
                return false;
            }
        }

        if (!currentAccount.withdraw(totalAmount)) {
            return false;
        }

        for (Map.Entry<BankNote, Integer> entry : banknotes.entrySet()) {
            state.removeCash(entry.getKey(), entry.getValue());
        }

        return true;
    }

    @Override
    public void deposit(Map<BankNote, Integer> banknotes) {
        if (currentAccount == null) {
            return;
        }

        int totalAmount = 0;

        ATMState state = atm.getState();

        for (Map.Entry<BankNote, Integer> entry : banknotes.entrySet()) {
            totalAmount += entry.getKey().getValue() * entry.getValue();
            state.addCash(entry.getKey(), entry.getValue());
        }

        currentAccount.deposit(totalAmount);
    }

    @Override
    public double checkBalance() {
        if (currentAccount == null) {
            return 0;
        }
        return currentAccount.getBalance();
    }
}
