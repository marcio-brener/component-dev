package Ex07;

public class PayGasBillTransaction extends Transaction {
    private PayBillUI ui;

    public PayGasBillTransaction(PayBillUI ui) {
        this.ui = ui;
    }

    @Override
    public void execute() {
        double amount = ui.requestBillAmount();
        System.out.println("Paying gas bill: " + amount);
    }
}