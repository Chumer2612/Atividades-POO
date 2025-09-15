//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Arthur", 12, 202310280);
        Professor professor = new Professor("Daniel", 32, 10000.0f);

        System.out.println("Nome do Aluno: " + aluno.getNome());
        System.out.println("Idade do Aluno: " + aluno.getIdade());
        System.out.println("Matricula do Aluno: " + aluno.getMatricula());

        System.out.println("Nome do Professor: " + professor.getNome());
        System.out.println("Idade do Professor: " + professor.getIdade());
        System.out.println("Salario do Professor: " + professor.getSalario());

    }
}