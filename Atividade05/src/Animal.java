public class Animal {
    protected String nome;
    protected Integer idade;
    public Animal(String nome, Integer idade){
        this.idade = idade;
        this.nome = nome;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
