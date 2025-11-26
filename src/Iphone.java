import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Iphone implements ReprodutorMusical,AparelhoTelefonico, NavegadorNaInternet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Iphone iphone = new Iphone();
        int option = -1;  // keeps menu running

        while (option != 0) {
            System.out.println("Bem vindo ao Iphone, escolha uma das opcoes a seguir:\n[1]- Reprodutor musical\n[2]- Aparelho telefonico\n[3]- Navegador na internet\n[0]- Desligar Iphone");
            option = scanner.nextInt();
            Random gerador = new Random();
            int numeroAleatorio = gerador.nextInt(90000000) + 10000000;
            switch (option) {

                case 1:

                    System.out.println("Selecione uma música: ");
                    String musica = scanner.next();

                    iphone.selecionarMusica(musica);

                    System.out.println("O usuário deseja tocar a música selecionada? ");
                    String resposta = scanner.next();
                {
                    if (resposta.equalsIgnoreCase("sim")) {
                        iphone.tocar(musica);
                    } else {
                        System.out.println("Desligando sistema de música...");
                        break;
                    }
                    System.out.println("O usuário deseja pausar a música selecionada? ");
                    {
                        String resposta2 = scanner.next();
                        {
                            if (resposta2.equalsIgnoreCase("sim")) {
                                iphone.pausar(musica);
                                break;
                            } else {
                                System.out.println("Continuar tocando: " + musica);
                                {
                                    break;
                                }
                            }
                        }
                    }
                }
                case 2:
                    System.out.println("Selecione uma das duas opções:\n[1] - Ligar\n[2] - Iniciar correio de voz  ");
                    int resposta3 = scanner.nextInt();
                    switch (resposta3) {

                        case 1:
                            System.out.println("Digite o número que deseja ligar: ");
                            String numero = scanner.next();
                            iphone.ligar(numero);

                            System.out.println("Deseja:\n[1]- Ligar para mais números?\n[2] - Desligar o aparelho telefonico do Iphone? ");
                            int resposta4 = scanner.nextInt();
                            switch (resposta4) {

                                case 1:
                                    int tentativas = 0;
                                    while (tentativas < 4) {

                                        System.out.println("Digite o número que deseja ligar: ");
                                        numero = scanner.next();
                                        tentativas++;
                                        {
                                            if (tentativas >= 4) {
                                                iphone.atender(numeroAleatorio);
                                            }
                                        }
                                    }
                                    break;


                                case 2:
                                    System.out.println("Desligando o aparelho telefonico do iphone...");

                                    break;
                            }
                        case 2:

                            iphone.iniciarCorreioVoz();
                            break;
                    }
                    break;                case 3:
                    ArrayList<String> urls = new ArrayList<>();
                    System.out.println("Digite o URL que gostaria de acessar: ");
                    String url = scanner.next();
                    urls.add(url);
                    iphone.exibirPagina(url);


                    System.out.println("\nGostaria de:\n[1]- Adicionar nova aba para outro URL?\n[2]- Atualizar a página?\n[3]-Fechar o navegador de internet? ");
                    int resposta5 = scanner.nextInt();
                    switch (resposta5) {

                        case 1:
                            //criar um loop onde pode se adicionar mais abas ate um certo limite, pra polpar tempo, alem disso,
                            //vai mostrar a quantidade de abas abertas
                            iphone.adicionarNovaAba();

                            while (urls.size() <= 4) {
                                System.out.println("Digite o URL que gostaria de acessar: ");
                                String url2 = scanner.next();
                                urls.add(url2);


                                System.out.println(urls.size());
                                {
                                    if (urls.size() > 4) {
                                        System.out.println("Chegou no limite das URLS(" + urls.size() + ")\n" + urls);
                                        break;
                                    }
                                }
                            }

                        case 2:
                            iphone.atualizarPagina();
                            break;

                        case 3:
                            System.out.println("Fechando a internet...");
                            break;


                    }
                    break;
            }
        }
    }

}






