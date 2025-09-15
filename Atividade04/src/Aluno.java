public class Aluno extends Pessoa {
    private Integer matricula;

    public Aluno(Integer matricula){
        this.matricula = matricula;
    }

    public Aluno(String nome, Integer idade, Integer matricula){
        super.nome = nome;
        super.idade = idade;
        this.matricula = matricula;
    }

    public void setMatricula(Integer matricula){
        this.matricula = matricula;
    }

    public Integer getMatricula(){
        return this.matricula;
    }
}
