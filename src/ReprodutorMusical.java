public interface ReprodutorMusical  {

    default void selecionarMusica(String musica){
        System.out.println("A musica selecionada foi: " +musica);
    }
    default void tocar(String musica){
        System.out.println("Tocando a musica: " +musica);
    }
    default void pausar(String musica){
        System.out.println("A musica " +musica+ " foi pausada");
    }
}
