//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Arthur", 25,2500.00f,1750.56f);
        Vendedor vendedor = new Vendedor("João", 2009, 1500.00f, 300.99f);

        System.out.println("Nome do Gerente: "+ gerente.nome);
        System.out.println("Matricula do Gerente: "+ gerente.matricula);
        System.out.println("Salario base do Gerente: "+gerente.salarioBase);
        gerente.calcularSalarioFinal(gerente.salarioBase);
        System.out.println();
        System.out.println("Nome do Vendedor: "+vendedor.nome);
        System.out.println("Matricula do Vendedor: "+vendedor.matricula);
        System.out.println("Salario do Gerente: "+vendedor.salarioBase);
        vendedor.calcularSalarioFinal(vendedor.salarioBase);


    }
}