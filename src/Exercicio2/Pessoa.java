package Exercicio2;

public class Pessoa {
    private String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public boolean contatar() {
        System.out.println("Contato realizado com " + nome);
        return true;
    }
}

