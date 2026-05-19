public class Pet {

    String nome;
    String especie;
    String raca;
    int idade;
    double peso;

    void apresentar() {

        System.out.println("Olá! Meu nome é " + nome +
                ", sou um " + especie +
                " da raça " + raca + ".");

        System.out.println("Tenho " + idade +
                " anos e peso " + peso + " kg.");
    }

    void aniversario() {

        idade++;

        System.out.println(nome + " fez aniversário!");
    }

    void avaliarPeso(double pesoIdeal) {

        if (peso < pesoIdeal) {
            System.out.println(nome + " está abaixo do peso ideal");
        } else if (peso == pesoIdeal) {
            System.out.println(nome + " está no peso ideal");
        } else {
            System.out.println(nome + " está acima do peso ideal");
        }
    }

    public static void main(String[] args) {

        Pet pet = new Pet();

        pet.nome = "Rex";
        pet.especie = "cachorro";
        pet.raca = "Labrador";
        pet.idade = 3;
        pet.peso = 28.5;

        pet.apresentar();

        pet.avaliarPeso(30.0);
    }
}