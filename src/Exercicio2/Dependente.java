package Exercicio2;

public class Dependente extends Pessoa {
    private int parentesco;

    public Dependente(String nome, int parentesco) {
        super(nome);
        this.parentesco = parentesco;
    }

    public int getParentesco() {
        return parentesco;
    }
}


