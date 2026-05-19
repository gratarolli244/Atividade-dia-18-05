public class Produto {

    String nome;
    double preco;
    int quantidadeEstoque;

    void vender(int quantidade) {

        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
        } else {
            System.out.println("Estoque insuficiente");
        }
    }

    void repor(int quantidade) {
        quantidadeEstoque += quantidade;
    }

    double calcularValorTotal() {
        return preco * quantidadeEstoque;
    }

    void exibirInformacoes() {

        System.out.println("Produto: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Estoque: " + quantidadeEstoque + " unidades");
        System.out.println("Valor total em estoque: R$ " + calcularValorTotal());
    }

    public static void main(String[] args) {

        Produto produto = new Produto();

        produto.nome = "Caneta Azul";
        produto.preco = 2.50;
        produto.quantidadeEstoque = 100;

        produto.vender(30);

        produto.exibirInformacoes();
    }
}