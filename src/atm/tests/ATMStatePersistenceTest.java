package atm.tests;

import atm.domain.ATMState;
import atm.persistence.TransactionStore;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ATMStatePersistenceTest {

    @Test
    void atmStateIsSavedAndLoadedCorrectly() {
        ATMState state = new ATMState();
        TransactionStore store = new TransactionStore();

        store.saveATMState(state);
        ATMState loadedState = store.loadATMState();

        assertNotNull(loadedState);
    }
}
