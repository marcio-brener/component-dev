package Ex07;

public class ConsoleWithdrawalUI implements WithdrawalUI {
    @Override
    public double requestWithdrawalAmount() {
        return 600.0;
    }

    @Override
    public void informInsufficientFunds() {
        System.out.println("Insufficient funds for withdrawal.");
    }
}