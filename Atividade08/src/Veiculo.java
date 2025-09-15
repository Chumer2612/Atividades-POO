public class Veiculo {
    protected String marca;
    protected String modelo;
    protected Integer ano;
    protected Double valorBase;

    public Veiculo(String marca, String modelo, Integer ano, Double valorBase){
     this.marca = marca;
     this.modelo = modelo;
     this.ano = ano;
     this.valorBase = valorBase;
    }

    public Veiculo(){
        this("-Sem Marca Cadastrada-", "-Sem Modelo Cadastrado-", 1900, 0.0);
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Integer getAno() {
        return ano;
    }

    public void setValorBase(Double valorBase) {
        this.valorBase = valorBase;
    }

    public Double getValorBase() {
        return valorBase;
    }

}

