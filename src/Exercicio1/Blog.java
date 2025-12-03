package Exercicio1;

import java.util.Date;
import java.util.Vector;

public class Blog {
    private Date dtCriacao;
    private String titulo;
    private UsuarioBlog dono;
    private Vector<Conteudo> conteudos;

    public Blog(String titulo, UsuarioBlog dono) {
        this.dtCriacao = new Date();
        this.titulo = titulo;
        this.dono = dono;
        this.conteudos = new Vector<>();
    }

    public void criarNota(String texto) {
        Nota nota = new Nota();
        nota.texto = texto;
        nota.dtCriacao = new Date();
        nota.autor = dono;

        conteudos.add(nota);
    }

    public void exibirConteudo() {
        System.out.println("=== Conteúdo do Blog: " + titulo + " ===");

        for (Conteudo c : conteudos) {
            System.out.println("\nAutor: " + c.autor.getEmail());
            System.out.println("Data: " + c.dtCriacao);
            System.out.println("Texto: " + c.texto);

            if (c instanceof Nota nota) {
                System.out.println("Comentários: " + nota.lerComentarios().size());
            }
        }
    }

    public void comentar(String textoComentario) {
        if (conteudos.isEmpty()) {
            System.out.println("Nenhuma nota para comentar.");
            return;
        }

        Conteudo ultimo = conteudos.lastElement();

        if (ultimo instanceof Nota nota) {
            Comentario c = new Comentario();
            c.dtCriacao = new Date();
            c.texto = textoComentario;
            c.autor = dono;
            nota.comentar(c);
        } else {
            System.out.println("O último conteúdo não é uma nota.");
        }
    }

    public Vector<Comentario> lerComentarios() {
        Vector<Comentario> todos = new Vector<>();

        for (Conteudo c : conteudos) {
            if (c instanceof Nota nota) {
                todos.addAll(nota.lerComentarios());
            }
        }
        return todos;
    }

    public void removeConteudo(int index) {
        if (index >= 0 && index < conteudos.size()) {
            conteudos.remove(index);
            dono.notificarExclusao();
        }
    }

    public Vector<Nota> lerNotas() {
        Vector<Nota> notas = new Vector<>();

        for (Conteudo c : conteudos) {
            if (c instanceof Nota nota) {
                notas.add(nota);
            }
        }

        return notas;
    }

}

