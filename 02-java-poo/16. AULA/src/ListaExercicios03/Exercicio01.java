package ListaExercicios03;

public class Exercicio01 {
    public static void main(String[] args) {
        // Criação do vetor de objetos
        Aluno[] alunos = new Aluno[4];
            alunos[0] = new Aluno("Luiz", 8.0, 9.0);
            alunos[1] = new Aluno("Patrícia", 5.0, 6.0);
            alunos[2] = new Aluno("Severino", 7.0, 7.5);
            alunos[3] = new Aluno("Jackson", 9.5, 8.5);

        // Percorrendo o vetor e exibindo no formato exato pedido
        for (Aluno aluno : alunos) {
            System.out.println(aluno.getNome() + " | média: " + aluno.calcularMedia());
        }
    }
}