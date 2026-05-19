public class Carro {

    String marca;
    String modelo;
    int ano;
    double velocidadeAtual;

    void acelerar(double valor) {
        velocidadeAtual += valor;
    }

    void frear(double valor) {
        velocidadeAtual -= valor;

        if (velocidadeAtual < 0) {
            velocidadeAtual = 0;
        }
    }

    void exibirDados() {
        System.out.println(marca);
        System.out.println(modelo);
        System.out.println(ano);
        System.out.println(velocidadeAtual);
    }

    public static void main(String[] args) {

        Carro carro = new Carro();

        carro.marca = "Fiat";
        carro.modelo = "Uno";
        carro.ano = 2019;

        carro.acelerar(40);
        carro.acelerar(20);

        carro.exibirDados();

        carro.frear(25);

        carro.exibirDados();
    }
}