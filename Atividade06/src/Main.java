//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Livro livro1 = new Livro("Desventuras em Serie", 2000, "Lemony Sticker");
    Revista revista = new Revista("Caras", 2019, 2036);
    Livro livro2 = new Livro("A Arte da Guerra", 1940, "Xin Sao");

        Publicacao[] acervo = new Publicacao[3];

        acervo[0] = livro1;
        acervo[1] = livro2;
        acervo[2] = revista;

        System.out.println("Acervod de Livro/Revista");
        for (Publicacao pub: acervo){
            pub.exibirInformacoes();
            System.out.println();
        }
    }
}