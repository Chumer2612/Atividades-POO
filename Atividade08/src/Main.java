//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        Carro carro = new Carro("Chevrolet", "Mustang", 2025, 300000.00,2);
        Moto moto = new Moto("Honda", "Bis", 2015, 15000.00, 300);

        System.out.println("Marca do Carro: "+carro.marca);
        System.out.println("Modelo do Carro: "+carro.modelo);
        System.out.println("Ano do Carro: "+carro.ano);
        System.out.println("Valor Base do Carro: R$"+carro.valorBase);
        System.out.println("Quantidade de Portas: "+carro.getQtdPortas());
        carro.revenda(carro.valorBase, carro.ano);
        System.out.println();
        System.out.println("Marca da Moto: "+moto.marca);
        System.out.println("Modelo da Moto: "+moto.modelo);
        System.out.println("Ano da Moto: "+moto.ano);
        System.out.println("Valor Base da Moto: R$"+moto.valorBase);
        System.out.println("Cilindradas: "+moto.getCilindrada());
        moto.revenda(moto.valorBase, moto.ano);
    }
}