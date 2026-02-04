package atm.tests;

import atm.domain.Account;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void depositIncreasesBalance() {
        Account account = new Account("alice", "1234", 1000);

        account.deposit(500);

        assertEquals(1500, account.getBalance());
    }

    @Test
    void withdrawDecreasesBalance() {
        Account account = new Account("alice", "1234", 1000);

        account.withdraw(200);

        assertEquals(800, account.getBalance());
    }

    @Test
    void withdrawingTooMuchDoesNotChangeBalance() {
        Account account = new Account("alice", "1234", 100);

        account.withdraw(500);

        assertEquals(100, account.getBalance());
    }
}
