package atm.persistence;

import atm.domain.ATMState;
import atm.domain.BankNote;
import atm.domain.Transaction;

import java.io.*;
import java.util.*;

public class TransactionStore {

    private static final String FILE_PATH = "atm_state.json";

    private final List<Transaction> transactions = new ArrayList<>();

    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> getAll() {
        return transactions;
    }

    // ---------------- ATM STATE PERSISTENCE (V1) ----------------

    public void saveATMState(ATMState state) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {

            writer.println("{");
            writer.println("\"totalCash\": " + state.getTotalCash() + ",");
            writer.println("\"receiptPaper\": " + state.getReceiptPaper() + ",");
            writer.println("\"inkLevel\": " + state.getInkLevel() + ",");

            writer.println("\"banknotes\": {");
            Iterator<Map.Entry<BankNote, Integer>> it = state.getBanknotes().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<BankNote, Integer> entry = it.next();
                writer.print("\"" + entry.getKey().name() + "\": " + entry.getValue());
                if (it.hasNext()) writer.print(",");
                writer.println();
            }
            writer.println("}");

            writer.println("}");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ATMState loadATMState() {
        File file = new File(FILE_PATH);
        ATMState state = new ATMState();

        if (!file.exists()) {
            return state;
        }

        // reset mutable state
        state.collectCash();
        state.addReceiptPaper(-state.getReceiptPaper());
        state.addInk(-state.getInkLevel());

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("\"receiptPaper\"")) {
                    state.addReceiptPaper(extractInt(line));
                }
                else if (line.startsWith("\"inkLevel\"")) {
                    state.addInk(extractInt(line));
                }
                else {
                    for (BankNote note : BankNote.values()) {
                        if (line.startsWith("\"" + note.name() + "\"")) {
                            state.addCash(note, extractInt(line));
                        }
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return state;
    }

    private int extractInt(String line) {
        return Integer.parseInt(line.replaceAll("[^0-9]", ""));
    }
}
