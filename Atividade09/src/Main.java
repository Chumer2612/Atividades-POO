//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Brunão", 123456789, 2025000, 7.8f);
        Professor professor = new Professor("Fernando", 1111111110, "Culinaria Avançada 2",12.0);

        System.out.println("Nome do Aluno: "+aluno.nome);
        System.out.println("CPF do Aluno: "+aluno.cpf);
        System.out.println("Matricula: "+aluno.getMatricula());
        System.out.println("Nota Final: "+aluno.getNotaFinal());
        Float nota = 0.0f;
        nota = aluno.getNotaFinal();
        aluno.verificarAprovacao(nota);
        System.out.println();
        System.out.println("Nome do Professor: "+professor.nome);
        System.out.println("CPF do Professor: "+professor.cpf);
        System.out.println("Disciplina: "+professor.getDiciplina());
        System.out.println("Carga Horaria: "+professor.getcargaHoraria());
        Double hora = 0.0;
        professor.calculaSalarioMensal(hora);


    }
}