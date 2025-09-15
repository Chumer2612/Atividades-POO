public class Professor extends Pessoa{
    private String diciplina;
    private Double cargaHoraria;

    public Professor(String nome, Integer cpf, String diciplina, Double cargaHoraria){
        super(nome, cpf);
        this.diciplina = diciplina;
        this.cargaHoraria = cargaHoraria;
    }

    public void setDiciplina(String diciplina) {
        this.diciplina = diciplina;
    }

    public String getDiciplina() {
        return diciplina;
    }

    public void setcargaHoraria(Double cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public Double getcargaHoraria() {
        return cargaHoraria;
    }

    void calculaSalarioMensal(Double valorHora){
        valorHora = cargaHoraria * 150;
        System.out.println("Seu Salario Total é R$"+valorHora);
    }

}
