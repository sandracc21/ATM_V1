package atm.services;

import atm.domain.Account;

public interface AuthService {

    Account authenticate(String username, String pin);
}
