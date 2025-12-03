package Exercicio1;

public class Main {
    public static void main(String[] args) {


        // 1. Criar usuário dono do blog
        UsuarioBlog usuario = new UsuarioBlog("AnaNunes@gmail.com");



        // 2. Criar o Blog
        Blog blog = new Blog("Meu Blog de Testes", usuario);


        // 3. Criar uma nota no blog
        System.out.println("\n--- Criando uma nova nota ---");
        blog.criarNota("Minha primeira nota no blog!");


        // 4. Exibir conteúdo atual do blog
        System.out.println("\n--- Exibindo conteúdo após criar nota ---");
        blog.exibirConteudo();


        // 5. Comentar na última nota
        System.out.println("\n--- Adicionando um comentário ---");
        blog.comentar("Primeiro comentário na nota!");


        // 6. Ler todos os comentários existentes
        System.out.println("\n--- Comentários do Blog ---");
        for (Comentario c : blog.lerComentarios()) {
            c.exibirConteudo();
        }

        // 7. Listar todas as notas
        System.out.println("\n--- Listando apenas as notas ---");
        for (Nota n : blog.lerNotas()) {
            System.out.println("Nota: " + n.getTexto());
        }


        // 8. Remover conteúdo (nota) e notificar o usuário
        System.out.println("\n--- Removendo primeira nota ---");
        blog.removeConteudo(0);  // remove a nota criada


        // 9. Tentar exibir conteúdo novamente após remoção
        System.out.println("\n--- Exibindo conteúdo após remoção ---");
        blog.exibirConteudo();

        System.out.println("\n=== Testes finalizados ===\n");
    }
}
