public class Funcionario {
    protected String nome;
    protected Integer matricula;
    protected Float salarioBase;

    public Funcionario(String nome, Integer matricula, Float salarioBase){
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setSalarioBase(Float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public Float getSalarioBase() {
        return salarioBase;
    }
}
