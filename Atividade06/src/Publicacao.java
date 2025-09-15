public class Publicacao {
    protected String titulo;
    protected Integer ano;

    public Publicacao(String titulo, Integer ano){
    this.titulo = titulo;
    this.ano = ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Integer getAno() {
        return ano;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void exibirInformacoes(){
        System.out.println("Titulo: "+ this.titulo);
        System.out.println("Ano da Publicação: "+this.ano);
    }
}
