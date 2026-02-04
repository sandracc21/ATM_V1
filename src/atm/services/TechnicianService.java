package atm.services;

import atm.domain.ATMState;
import atm.domain.BankNote;

import java.util.Map;

public class TechnicianService {

    private final ATMState state;

    // simple V1 technician credentials
    private static final String TECH_USER = "tech";
    private static final String TECH_PIN = "9999";

    public TechnicianService(ATMState state) {
        this.state = state;
    }

    // -------- AUTHENTICATION (V1) --------
    public boolean authenticate(String username, String pin) {
        return TECH_USER.equals(username) && TECH_PIN.equals(pin);
    }

    // -------- DIAGNOSIS ONLY --------
    public void displayATMStatus() {
        System.out.println("Total Cash: " + state.getTotalCash());
        System.out.println("Receipt Paper: " + state.getReceiptPaper());
        System.out.println("Ink Level: " + state.getInkLevel());
        System.out.println("Firmware Version: " + state.getFirmwareVersion());
        System.out.println("Hardware Version: " + state.getHardwareVersion());

        System.out.println("Banknotes:");
        for (Map.Entry<BankNote, Integer> entry : state.getBanknotes().entrySet()) {
            System.out.println("  " + entry.getKey().name() + ": " + entry.getValue());
        }
    }

    // -------- MAINTENANCE (NO UPGRADES IN V1) --------
    public void refillPaper(int amount) {
        state.addReceiptPaper(amount);
    }

    public void refillInk(int amount) {
        state.addInk(amount);
    }

    public void addCash(BankNote note, int count) {
        state.addCash(note, count);
    }

    public void collectCash() {
        state.collectCash();
    }
}
