package ListaExercicios03;

public class Exercicio08 {
    public static void main(String[] args) {
        Livro[] livros = {
            new Livro("Dom Casmurro", "Machado de Assis", 35.90),
            new Livro("Java: Como Programar", "Deitel", 289.00),
            new Livro("O Cortiço", "Aluísio Azevedo", 29.90),
            new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 42.50),
            new Livro("Lógica de Programação", "Forbellone", 89.90)
        };

        String autor1 = "Machado de Assis";
        String autor2 = "Clarice Lispector";

        System.out.println(autor1 + ": " + contarPorAutor(livros, autor1) + " livro(s)");
        System.out.println(autor2 + ": " + contarPorAutor(livros, autor2) + " livro(s)");
    }

    public static int contarPorAutor(Livro[] livros, String autor) {
        int contador = 0;

        for (Livro livro : livros) {
            if (livro.getAutor().equals(autor)) {
                contador++;
            }
        }

        return contador;
    }
}