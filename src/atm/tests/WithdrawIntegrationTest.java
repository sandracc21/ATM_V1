package atm.tests;

import atm.domain.Account;
import atm.domain.WithdrawTransaction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WithdrawIntegrationTest {

    @Test
    void withdrawDoesNotChangeAccountBalance() {
        Account account = new Account("bob", "4321", 500);

        new WithdrawTransaction(200);

        assertEquals(500, account.getBalance());
    }

    @Test
    void withdrawWithInsufficientFundsDoesNotChangeBalance() {
        Account account = new Account("bob", "4321", 100);

        new WithdrawTransaction(300);

        assertEquals(100, account.getBalance());
    }
}
