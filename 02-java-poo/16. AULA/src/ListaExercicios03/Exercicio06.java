package ListaExercicios03;

public class Exercicio06 {
    public static void main(String[] args) {
        Aluno[] alunos = new Aluno[4];
        alunos[0] = new Aluno("Luiz", 8.0, 9.0);
        alunos[1] = new Aluno("Patrícia", 5.0, 6.0);
        alunos[2] = new Aluno("Severino", 7.0, 7.5);
        alunos[3] = new Aluno("Jackson", 9.5, 8.5);

        exibirResultadoBusca(alunos, "Severino");
        exibirResultadoBusca(alunos, "Fernanda");
    }

    public static int buscarPorNome(Aluno[] alunos, String nome) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equals(nome)) {
                return i;
            }
        }
        return -1;
    }

    private static void exibirResultadoBusca(Aluno[] alunos, String nomeBuscado) {
        int indice = buscarPorNome(alunos, nomeBuscado);
        if (indice != -1) {
            Aluno encontrado = alunos[indice];
            System.out.println(encontrado.getNome() + " | média: " + encontrado.calcularMedia());
        } else {
            System.out.println(nomeBuscado + ": aluno não encontrado.");
        }
    }
}