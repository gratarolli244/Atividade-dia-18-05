public class Aluno {

    String nome;
    String matricula;
    double nota1;
    double nota2;

    double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    boolean aprovado() {
        return calcularMedia() >= 6;
    }

    void exibirBoletim() {

        System.out.println("Aluno: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Media: " + calcularMedia());

        if (aprovado()) {
            System.out.println("Situacao: APROVADO");
        } else {
            System.out.println("Situacao: REPROVADO");
        }
    }

    public static void main(String[] args) {

        Aluno aluno = new Aluno();

        aluno.nome = "João Marcolino";
        aluno.matricula = "2024001";
        aluno.nota1 = 7.7;
        aluno.nota2 = 9.2;

        aluno.exibirBoletim();
    }
}