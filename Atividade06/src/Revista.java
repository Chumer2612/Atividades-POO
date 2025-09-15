public class Revista extends Publicacao {

    private Integer edicao;
    public Revista(String titulo, Integer ano, Integer edicao){
        super(titulo,ano);
        this.edicao = edicao;
    }

    public void setEdicao(Integer edicao) {
        this.edicao = edicao;
    }

    public Integer getEdicao() {
        return edicao;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("Informações Revista");
        super.exibirInformacoes();
        System.out.println("Edição; " + this.edicao);
    }

}