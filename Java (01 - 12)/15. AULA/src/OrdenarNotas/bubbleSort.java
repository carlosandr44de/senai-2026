package OrdenarNotas;

public class BubbleSort {
    public static void ordenar(double[] vetor) {
        int n = vetor.length;

        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    double aux = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = aux;
                    trocou = true;
                }
            }

            if (!trocou) {
                break;
            }
        }
    }
}