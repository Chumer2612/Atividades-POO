public class Livro extends Publicacao{
    private String autor;

    public Livro(String titulo, Integer ano, String autor){
        super(titulo, ano);
        this.autor = autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public void exibirInformacoes(){
        System.out.println("Informações Livro");
        super.exibirInformacoes();
        System.out.println("Nome do Autor; "+ this.autor);
    }
}
