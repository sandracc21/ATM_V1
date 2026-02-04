package atm.domain;

public enum BankNote {
    TWENTY(20),
    FIFTY(50);

    private final int value;

    BankNote(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
