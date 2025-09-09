package Ex07;

public class DepositTransaction extends Transaction {
    private DepositUI ui;

    public DepositTransaction(DepositUI ui) {
        this.ui = ui;
    }

    @Override
    public void execute() {
        double amount = ui.requestDepositAmount();
        System.out.println("Depositing: " + amount);
    }
}