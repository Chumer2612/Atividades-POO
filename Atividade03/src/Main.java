//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        contaBancaria contabancaria = new contaBancaria();

        contabancaria.setNumero(1234);
        contabancaria.setTitular("João");
        contabancaria.setSaldo(0.0);

        System.out.println("Titular da Conta: " + contabancaria.getTitular());
        System.out.println("Nº da Conta: " + contabancaria.getNumero());
        System.out.println("Saldo Atual da Conta: " + contabancaria.getSaldo());

        contabancaria.depositar(250);
        contabancaria.depositar(300);

        contabancaria.sacar(100);
        contabancaria.sacar(1000);
    }
}