package Ex05;
public class Pagamentos {
    public static void pagarConta(Sacavel conta, double valor) {
        if (conta instanceof ContaBancaria) {
            ContaBancaria cb = (ContaBancaria) conta;
            System.out.println("Saldo antes: " + cb.getSaldo());
            conta.sacar(valor);
            System.out.println("Saldo depois: " + cb.getSaldo());
        }
    }
}
