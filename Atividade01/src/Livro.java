public class Livro {
    private String titulo;
    private String autor;
    private String anoPublicacao;
    private Float preco;


    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public String getAutor(){
        return this.autor;
    }

    public void setAnoPublicacao(String anoPublicacao){
        this.anoPublicacao = anoPublicacao;
    }

    public String getAnoPublicacao(){
        return this.anoPublicacao;
    }

    public void setPreco(Float preco){
        this.preco = preco;
    }

    public Float getPreco(){
        return this.preco;
    }
}