public class Gerente extends Funcionario {
    private Float bonusMensal;
    public Gerente(String nome, Integer matricula, Float salarioBase, Float bonusMensal){
        super(nome, matricula, salarioBase);
        this.bonusMensal = bonusMensal;
    }

    public void setBonusMensal(Float bonusMensal) {
        this.bonusMensal = bonusMensal;
    }

    public Float getBonusMensal() {
        return bonusMensal;
    }

    public void calcularSalarioFinal(Float salarioBase){
        salarioBase = bonusMensal+salarioBase;
        System.out.println("Salario com Bonus Mensal: R$"+salarioBase);
    }
}
