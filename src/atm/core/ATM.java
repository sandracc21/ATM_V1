package atm.core;

import atm.domain.ATMState;

public class ATM {

    private final ATMState state;

    public ATM(ATMState state) {
        this.state = state;
    }

    public ATMState getState() {
        return state;
    }
}
