package Ex05;
public class Main {
    public static void main(String[] args) {
        ContaCorrente conta1 = new ContaCorrente(1000);
        Pagamentos.pagarConta(conta1, 200); // Funciona

        ContaPoupanca conta2 = new ContaPoupanca(1000);
        // Pagamentos.pagarConta(conta2, 200); // Erro de compilação — evita problemas em runtime
    }
}
