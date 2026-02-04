package atm.domain;

public class WithdrawTransaction extends Transaction {

    public WithdrawTransaction(double amount) {
        super(amount);
    }

    @Override
    public void apply(Account account) {
        account.withdraw(amount);
    }
}
