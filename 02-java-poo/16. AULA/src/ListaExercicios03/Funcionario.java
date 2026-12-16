package ListaExercicios03;

public class Funcionario {
    // Atributos (privados)
    private String nome;
    private double salario;

    // Construtor
    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    // Métodos
    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public double aumentarSalario(double percentual) {
        if (percentual <= 0 || percentual > 30) {
            System.out.println("Percentual inválido");
        }
        return salario += salario * (percentual / 100);
    }
}
