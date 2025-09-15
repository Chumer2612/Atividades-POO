public class Produto {
    private Integer codigo;
    private String nome;
    private Float precoUnitario;

    public Produto(Integer codigo, String nome, Float precoUnitario){
        this.codigo = codigo;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public void setPrecoUnitario(Float precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public Float getPrecoUnitario() {
        return precoUnitario;
    }


}
