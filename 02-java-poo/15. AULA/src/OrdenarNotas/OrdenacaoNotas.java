package OrdenarNotas;

public class OrdenacaoNotas {
    public static void main(String[] args) {
        double[] vetor = {7.5, 9.0, 4.5, 8.0, 6.0};

        BubbleSort.ordenar(vetor);

        System.out.println("Notas ordenadas:");
        for (double nota : vetor) {
            System.out.print(nota + " ");
        }
        System.out.println();
    }
}