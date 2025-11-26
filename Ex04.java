package provaFinal;

public class Ex04 {

    public static void main(String[] args) {

        int[] vetor1 = {1, 3, 5, 7, 9};
        int[] vetor2 = {5, 3, 1};

        System.out.println("Vetor 1 é min-heap? " + ehMinHeap(vetor1));
        System.out.println("Vetor 2 é min-heap? " + ehMinHeap(vetor2));
    }

    public static boolean ehMinHeap(int[] vetor) {

        for (int i = 0; i < vetor.length; i++) {

            int posFilhoEsquerda = 2 * i + 1;
            int posFilhoDireita  = 2 * i + 2;

            if (posFilhoEsquerda < vetor.length) {
                if (vetor[i] > vetor[posFilhoEsquerda]) {
                    return false;
                }
            }

            if (posFilhoDireita < vetor.length) {
                if (vetor[i] > vetor[posFilhoDireita]) {
                    return false;
                }
            }
        }

        return true;
    }
}

