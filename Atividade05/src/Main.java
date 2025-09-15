//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Animal animal = new Animal("Dog",10);
    Animal animal2 = new Animal("Cat", 5);
    Cachorro cachorro = new Cachorro();
    Gato gato = new Gato();
        System.out.println("Nome do Cachorro: "+ animal.getNome());
        System.out.println("Idade do Cachorro: "+ animal.getIdade());
        System.out.println("Som do Cachorro: ");
        cachorro.latir();
        System.out.println("--------------------------------------------");
        System.out.println("Nome do Gato: "+ animal2.getNome());
        System.out.println("Idade do Gato: "+ animal2.getIdade());
        gato.miar();

    }
}