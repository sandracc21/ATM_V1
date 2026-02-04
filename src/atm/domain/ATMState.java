package atm.domain;

import java.util.EnumMap;
import java.util.Map;

public class ATMState {

    private int receiptPaper;
    private int inkLevel;

    // DISPLAY-ONLY in V1
    private final double firmwareVersion;
    private final double hardwareVersion;

    private final Map<BankNote, Integer> banknotes;

    public ATMState() {
        this.receiptPaper = 100;
        this.inkLevel = 100;
        this.firmwareVersion = 1.0;
        this.hardwareVersion = 1.0;
        this.banknotes = new EnumMap<>(BankNote.class);
    }

    // ---------------- CASH ----------------

    public int getTotalCash() {
        int total = 0;
        for (Map.Entry<BankNote, Integer> entry : banknotes.entrySet()) {
            total += entry.getKey().getValue() * entry.getValue();
        }
        return total;
    }

    public Map<BankNote, Integer> getBanknotes() {
        return banknotes;
    }

    public void addCash(BankNote note, int count) {
        banknotes.put(note, banknotes.getOrDefault(note, 0) + count);
    }

    public boolean removeCash(BankNote note, int count) {
        int available = banknotes.getOrDefault(note, 0);
        if (available < count) {
            return false;
        }
        banknotes.put(note, available - count);
        return true;
    }

    public void collectCash() {
        banknotes.clear();
    }

    // ---------------- PAPER & INK ----------------

    public int getReceiptPaper() {
        return receiptPaper;
    }

    public void addReceiptPaper(int amount) {
        receiptPaper += amount;
    }

    public int getInkLevel() {
        return inkLevel;
    }

    public void addInk(int amount) {
        inkLevel += amount;
    }

    // ---------------- DISPLAY-ONLY VERSIONS ----------------

    public double getFirmwareVersion() {
        return firmwareVersion;
    }

    public double getHardwareVersion() {
        return hardwareVersion;
    }
}
