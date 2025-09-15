public class Moto extends Veiculo{
    private Integer cilindrada;
    private Double valorRevenda;
    public Moto(String marca, String modelo, Integer ano, Double valorBase, Integer cilindrada){
        super(marca, modelo, ano, valorBase);
        this.cilindrada = cilindrada;
    }

    public void setValorRevenda(Double valorRevenda) {
        this.valorRevenda = valorRevenda;
    }

    public Double getValorRevenda() {
        return valorRevenda;
    }

    public void setCilindrada(Integer cilindrada) {
        this.cilindrada = cilindrada;
    }

    public Integer getCilindrada() {
        return cilindrada;
    }

    public void revenda(Double valorBase, Integer ano){
        if (ano == 2025) {
            System.out.println("O Valor de Revenda sera: R$"+this.valorBase);
        }
        else{

            valorRevenda = valorBase * (0.05 * (2025 - ano));
            System.out.println("O Valor da Revenda baseado no ano vai ser: R$" + this.valorRevenda);
        }
    }
}
