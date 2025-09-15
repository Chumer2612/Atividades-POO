public class Carro extends Veiculo{
    private Integer qtdPortas;
    private Double valorRevenda;

    public Carro(String marca, String modelo, Integer ano, Double valorBase, Integer qtdPortas){
        super(marca, modelo, ano, valorBase);
        this.qtdPortas = qtdPortas;
    }

    public void setQtdPortas(Integer qtdPortas) {
        this.qtdPortas = qtdPortas;
    }

    public Integer getQtdPortas() {
        return qtdPortas;
    }

    public void setValorRevenda(Double valorRevenda) {
        this.valorRevenda = valorRevenda;
    }

    public Double getValorRevenda() {
        return valorRevenda;
    }

    public void revenda(Double valorBase, Integer ano){
        if (ano == 2025) {
            System.out.println("O Valor de Revenda sera: R$"+this.valorBase);
        }
        else{

            valorRevenda = valorBase * (0.10 * (2025 - ano));
            System.out.println("O Valor da Revenda baseado no ano vai ser: R$" + this.valorRevenda);
        }
    }
}
