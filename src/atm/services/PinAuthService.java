package atm.services;

import atm.domain.Account;
import java.util.Map;

public class PinAuthService implements AuthService {

    private final Map<String, Account> accounts;

    public PinAuthService(Map<String, Account> accounts) {
        this.accounts = accounts;
    }

    @Override
    public Account authenticate(String username, String pin) {
        Account account = accounts.get(username);
        if (account != null && account.getPin().equals(pin)) {
            return account;
        }
        return null;
    }
}
