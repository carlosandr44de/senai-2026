package ListaExercicios03;

public class Exercicio07 {
    public static void main(String[] args) {
        Funcionario[] funcionarios = {
            new Funcionario("Ricardo", 2500.0),
            new Funcionario("Tereza", 3200.0),
            new Funcionario("Josué", 4100.0),
            new Funcionario("Marlene", 1800.0)
        };

        // 1. Tenta aplicar 40% de aumento ao primeiro funcionário (índice 0)
        funcionarios[0].aumentarSalario(40);

        // 2. Aplica 10% a todos e exibe o salário antes e depois
        for (Funcionario funcionario : funcionarios) {
            double salarioAntes = funcionario.getSalario();
            funcionario.aumentarSalario(10);
            double salarioDepois = funcionario.getSalario();

            System.out.printf("%s | R$ %.2f -> R$ %.2f%n",
                    funcionario.getNome(), salarioAntes, salarioDepois);
        }
    }
}