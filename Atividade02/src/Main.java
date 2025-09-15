//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("================================================================");
        System.out.println("Carro 1");
        Carro carro = new Carro();
        carro.setMarca("Ford");
        carro.setModelo("Mustang");
        carro.setAno(2020);

        System.out.println("Marca: " + carro.getMarca());
        System.out.println("Modelo: " + carro.getModelo());
        System.out.println("Ano: " + carro.getAno());
        carro.acelerar(60);
        carro.acelerar(40);
        carro.freiar(25);

        System.out.println("===================================================================");
        System.out.println("Carro 2");

        Carro carro2 = new Carro("Ford", "Mustang",2000);

        System.out.println("Marca: " + carro2.getMarca());
        System.out.println("Modelo: " + carro2.getModelo());
        System.out.println("Ano: " + carro2.getAno());
        carro2.acelerar(20);
        carro2.acelerar(40);
        carro2.freiar(10);



        }
    }
