package Ex07;

public class TransferTransaction extends Transaction {
    private TransferUI ui;

    public TransferTransaction(TransferUI ui) {
        this.ui = ui;
    }

    @Override
    public void execute() {
        double amount = ui.requestTransferAmount();
        System.out.println("Transferring: " + amount);
    }
}