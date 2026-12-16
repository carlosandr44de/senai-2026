package ExercicioFuncionario;

public class Funcionario {
    
    // Atributos
    private String nome;
    private String cpf;
    private double salario;

    public Funcionario (String nome, String cpf, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome + " | CPF: " + cpf );
        System.out.printf("Salário: R$ %.2f%n", salario);
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSalario() {
        return salario;
    }
    
    @Override
    public String toString() {
        return "Funcionario [nome=" + nome + ", cpf=" + cpf + ", salario=" + salario + "]";
    }
}
