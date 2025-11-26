import java.util.Random;

public interface AparelhoTelefonico {
        default void ligar(String numero){
            System.out.println("Ligando para o numero: " +numero);
        }
        default void atender(int numero){
            System.out.println("Atendendo ligacao do numero: " +numero);
        }
        default void iniciarCorreioVoz(){
            Random gerador1 = new Random();
            int numeroAleatorio2 = gerador1.nextInt(90) + 10;
            System.out.println("Seu correio de voz possui " +numeroAleatorio2+ " mensagens.");
        }
}
