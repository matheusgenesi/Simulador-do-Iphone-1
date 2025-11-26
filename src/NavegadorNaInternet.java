import java.util.Random;

public interface NavegadorNaInternet {
    default void exibirPagina(String url){
        System.out.println("Carregando a pagina: " +url);
    }
    default void adicionarNovaAba(){
        System.out.println("Começando a adicionar novas abas...\n");
    }
    default void atualizarPagina(){
        Random updates = new Random();
        int numeroAleatorio3 = updates.nextInt(9) + 1;
        System.out.println("Pagina(s) atualizada(s), voce recebeu " +numeroAleatorio3+ " novas notificações");
    }
}
