//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto(0001, "Maizena", 5.25f);
        Produto p2 = new Produto(0002, "Farinha", 3.99f);
        Produto p3 = new Produto(0003, "Arroz", 20.00f);

        Pedidos pedidos1 = new Pedidos(3762,"25/09/2025", 0.00f);

        pedidos1.adicionarProduto(p1,2);
        pedidos1.adicionarProduto(p2,4);
        pedidos1.adicionarProduto(p3,6);

        System.out.println("Numero do Pedido: "+pedidos1.getNumero());
        System.out.println("Data: "+pedidos1.getData());
        System.out.println("Valor Total: R$"+pedidos1.getValorTotal());
    }
}