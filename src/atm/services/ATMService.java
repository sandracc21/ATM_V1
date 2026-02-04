package atm.services;

import atm.domain.BankNote;
import java.util.Map;

public interface ATMService {

    boolean withdraw(Map<BankNote, Integer> banknotes);

    void deposit(Map<BankNote, Integer> banknotes);

    double checkBalance();
}
