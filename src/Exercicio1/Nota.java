package Exercicio1;

import java.util.Vector;

public class Nota extends Conteudo {
    private Vector<Comentario> comentarios;

    public Nota() {
        this.comentarios = new Vector<>();
    }

    public void comentar(Comentario comentario) {
        if (comentario != null) {
            comentarios.add(comentario);
        }
    }

    public Vector<Comentario> lerComentarios() {
        return comentarios;
    }
    public void finalizar() {
        System.out.println("Nota finalizada.");
    }
}
