package Ex07;

public class Main {
    public static void main(String[] args) {
        Transaction deposit = new DepositTransaction(new ConsoleDepositUI());
        Transaction withdrawal = new WithdrawalTransaction(new ConsoleWithdrawalUI());
        Transaction transfer = new TransferTransaction(new ConsoleTransferUI());
        Transaction payBill = new PayGasBillTransaction(new ConsolePayBillUI());

        deposit.execute();
        withdrawal.execute();
        transfer.execute();
        payBill.execute();
    }
}
