package Exercicio2;

public class Main {
    public static void main(String[] args) {

        Funcionario f = new Funcionario("Carlos", 123, "ABC-1234");
        Dependente d1 = new Dependente("Ana", 1);
        f.adicionarDependente(d1);

        Automovel a1 = new Automovel("Fiat", "Uno", "Branco", "ABC-1234");
        Automovel a2 = new Automovel("VW", "Gol", "Preto", "XYZ-9999");

        f.contatar();

        System.out.println("\nTestando veículos:");
        f.verificarVeiculo(a1);
        f.verificarVeiculo(a2);
    }
}

