//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro();
        livro.setTitulo("JoJo Bizarre Adventures");
        livro.setAutor("Araki");
        livro.setAnoPublicacao("2013");
        livro.setPreco(39.99f);

        System.out.println("Titulo: "+livro.getTitulo());
        System.out.println("Autor: "+livro.getAutor());
        System.out.println("Ano da Publicação: "+livro.getAnoPublicacao());
        System.out.println("Preço: R$"+livro.getPreco());
    }
}