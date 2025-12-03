package Exercicio1;

public class UsuarioBlog {
    private String email;

    public UsuarioBlog(String email) {
        this.email = email;
    }

    public void notificarExclusao() {
        System.out.println("O usuário " + email + " foi notificado sobre a exclusão de um conteúdo.");
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}