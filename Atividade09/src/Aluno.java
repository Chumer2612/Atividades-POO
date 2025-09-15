public class Aluno extends Pessoa{
    private Integer matricula;
    private Float notaFinal;

    public Aluno(String nome, Integer cpf, Integer matricula, Float notaFinal){
        super(nome, cpf);
        this.matricula = matricula;
        this.notaFinal = notaFinal;
    }

    public void setMatricula(Integer matricula) {
        this.matricula = matricula;
    }

    public Integer getMatricula() {
        return matricula;
    }

    public void setNotaFinal(Float notaFinal) {
        this.notaFinal = notaFinal;
    }

    public Float getNotaFinal() {
        return notaFinal;
    }

    void verificarAprovacao(Float notaFinal){
        if(notaFinal >= 6){
            System.out.println("Você foi aprovado!");

        }else{
            System.out.println("Você não foi aprovado!");
        }
    }
}
