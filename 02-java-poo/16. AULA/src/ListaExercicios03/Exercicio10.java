package ListaExercicios03;

public class Exercicio10 {
    public static void main(String[] args) {
        int[] numeros = {42, 7, 19, 3, 25};

        System.out.print("Antes: ");
        exibirVetor(numeros);

        bubbleSort(numeros);

        System.out.print("Depois: ");
        exibirVetor(numeros);
    }

    public static void bubbleSort(int[] vetor) {
        for (int i = 0; i < vetor.length - 1; i++) {
            for (int j = 0; j < vetor.length - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
    }

    private static void exibirVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
            if (i < vetor.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}