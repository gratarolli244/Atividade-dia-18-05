public class ContaBancaria {

    String titular;
    String numeroConta;
    double saldo;

    void depositar(double valor) {

        if (valor > 0) {
            saldo += valor;
        }
    }

    void sacar(double valor) {

        if (valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }

    void exibirExtrato() {

        System.out.println("===== Extrato =====");
        System.out.println("Titular: " + titular);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("===================");
    }

    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria();

        conta.titular = "Carlos Souza";
        conta.numeroConta = "0042-7";
        conta.saldo = 0;

        conta.depositar(1500.00);
        conta.depositar(250.00);

        conta.sacar(300.00);

        conta.exibirExtrato();
    }
}