package ListaExercicios03;

public class Aluno {

    // Atributos (privados)
    private String nome;
    private double nota1;
    private double nota2;

    // Construtor
    public Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    // Métodos
    // Getters (ctrl + .)
    public String getNome() {
        return nome;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double calcularMedia() {
        return (this.nota1 + this.nota2) / 2.0;
    }
}