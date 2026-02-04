package atm.tests;

import atm.domain.Account;
import atm.services.PinAuthService;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class PinAuthTest {

    @Test
    void correctPinAuthenticatesSuccessfully() {
        Account account = new Account("1234", "1234", 1000);

        Map<String, Account> accounts = new HashMap<>();
        accounts.put("1234", account);

        PinAuthService authService = new PinAuthService(accounts);

        Account result = authService.authenticate("1234", "1234");

        assertNotNull(result);
    }

    @Test
    void wrongPinFailsAuthentication() {
        Account account = new Account("1234", "1234", 1000);

        Map<String, Account> accounts = new HashMap<>();
        accounts.put("1234", account);

        PinAuthService authService = new PinAuthService(accounts);

        Account result = authService.authenticate("1234", "0000");

        assertNull(result);
    }
}
