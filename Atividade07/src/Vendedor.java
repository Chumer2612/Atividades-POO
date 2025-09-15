public class Vendedor extends Funcionario{
    private Float comissao;
    public Vendedor(String nome, Integer matricula, Float salarioBase, Float comissao){
        super(nome,matricula,salarioBase);
        this.comissao = comissao;
    }

    public void setComissao(Float comissao) {
        this.comissao = comissao;
    }

    public Float getComissao() {
        return comissao;
    }

    public void calcularSalarioFinal(Float salarioBase){
        salarioBase = comissao+salarioBase;
        System.out.println("Salario com Comissão: R$"+salarioBase);
    }
}
