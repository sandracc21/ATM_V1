package atm.v1;

import atm.core.ATM;
import atm.domain.*;
import atm.persistence.TransactionStore;
import atm.services.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainV1 {

    public static void main(String[] args) {

        TransactionStore store = new TransactionStore();
        ATMState state = store.loadATMState();
        ATM atm = new ATM(state);

        Map<String, Account> accounts = new HashMap<>();
        accounts.put("alice", new Account("alice", "1234", 1000));
        accounts.put("bob", new Account("bob", "4321", 500));

        AuthService authService = new PinAuthService(accounts);
        ATMServiceImpl atmService = new ATMServiceImpl(atm);
        TechnicianService technicianService = new TechnicianService(state);

        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Customer");
        System.out.println("2. Technician");
        System.out.print("Choose role: ");
        int role = scanner.nextInt();
        scanner.nextLine();

        // ---------------- CUSTOMER ----------------
        if (role == 1) {
            System.out.print("Username: ");
            String username = scanner.nextLine();
            System.out.print("PIN: ");
            String pin = scanner.nextLine();

            Account account = authService.authenticate(username, pin);
            if (account == null) {
                System.out.println("Authentication failed.");
                return;
            }

            atmService.setCurrentAccount(account);

            while (true) {
                System.out.println("\n=== CUSTOMER MENU (V1) ===");
                System.out.println("1. Withdraw");
                System.out.println("2. Deposit");
                System.out.println("3. Check Balance");
                System.out.println("0. Exit");

                int choice = scanner.nextInt();
                if (choice == 0) return;

                if (choice == 3) {
                    System.out.println("Balance: " + atmService.checkBalance());
                    continue;
                }

                Map<BankNote, Integer> notes = new HashMap<>();

                System.out.print("Number of 20s: ");
                int t20 = scanner.nextInt();
                System.out.print("Number of 50s: ");
                int t50 = scanner.nextInt();

                notes.put(BankNote.TWENTY, t20);
                notes.put(BankNote.FIFTY, t50);

                int total =
                        t20 * BankNote.TWENTY.getValue() +
                                t50 * BankNote.FIFTY.getValue();

                // -------- WITHDRAW --------
                if (choice == 1) {

                    if (atmService.checkBalance() < total) {
                        System.out.println("❌ Insufficient funds.");
                        continue;
                    }

                    if (state.getReceiptPaper() <= 0) {
                        System.out.println("❌ ATM out of paper.");
                        continue;
                    }

                    if (state.getBanknotes().getOrDefault(BankNote.TWENTY, 0) < t20 ||
                            state.getBanknotes().getOrDefault(BankNote.FIFTY, 0) < t50) {
                        System.out.println("❌ Not enough cash in ATM.");
                        continue;
                    }

                    boolean success = atmService.withdraw(notes);

                    if (success) {
                        state.addReceiptPaper(-1);
                        state.addInk(-1);
                        store.saveATMState(state);
                        System.out.println("✅ Withdrawal successful.");
                    }
                }

                // -------- DEPOSIT --------
                if (choice == 2) {
                    atmService.deposit(notes);
                    store.saveATMState(state);
                    System.out.println("✅ Deposit successful.");
                }
            }
        }

        // ---------------- TECHNICIAN (DIAGNOSIS ONLY) ----------------
        if (role == 2) {
            System.out.print("Technician username: ");
            String tUser = scanner.nextLine();
            System.out.print("Technician PIN: ");
            String tPin = scanner.nextLine();

            if (!technicianService.authenticate(tUser, tPin)) {
                System.out.println("Authentication failed.");
                return;
            }

            technicianService.displayATMStatus();
        }
    }
}
