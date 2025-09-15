public class Professor extends Pessoa {
    private Float salario;

    public Professor(Float salario){
        this.salario = salario;
    }

    public Professor(String nome, Integer idade, Float salario){
        super.nome = nome;
        super.idade = idade;
        this.salario = salario;
    }

    public void setSalario(Float Salario){
        this.salario = salario;
    }

    public Float getSalario(){
        return this.salario;
    }
}
