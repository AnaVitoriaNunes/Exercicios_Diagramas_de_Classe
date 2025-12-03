package Exercicio1;

import java.util.Date;

public class Conteudo {

    protected Date dtCriacao;
    protected String texto;
    protected UsuarioBlog autor;

    public Conteudo() {
        this.dtCriacao = new Date(); // data automática
    }

    public void exibirConteudo() {
        System.out.println("Autor: " + (autor != null ? autor.getEmail() : "desconhecido"));
        System.out.println("Data: " + dtCriacao);
        System.out.println("Texto: " + texto);
    }

    public Date getDtCriacao() {
        return dtCriacao;
    }

    public void setDtCriacao(Date dtCriacao) {
        this.dtCriacao = dtCriacao;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public UsuarioBlog getAutor() {
        return autor;
    }

    public void setAutor(UsuarioBlog autor) {
        this.autor = autor;
    }
}
