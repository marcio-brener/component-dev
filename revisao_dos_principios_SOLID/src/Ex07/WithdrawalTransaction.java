package Ex07;

public class WithdrawalTransaction extends Transaction {
    private WithdrawalUI ui;

    public WithdrawalTransaction(WithdrawalUI ui) {
        this.ui = ui;
    }

    @Override
    public void execute() {
        double amount = ui.requestWithdrawalAmount();
        System.out.println("Withdrawing: " + amount);

        if (amount > 500) { // Regra simulada
            ui.informInsufficientFunds();
        }
    }
}