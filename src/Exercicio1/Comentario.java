package Exercicio1;

public class Comentario extends Conteudo {

    public Comentario() {
        this.dtCriacao = new java.util.Date();
    }

    public void finalizar() {
        System.out.println("Comentário finalizado.");
    }
}

