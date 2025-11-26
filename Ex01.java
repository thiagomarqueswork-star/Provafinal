package provaFinal;

import java.util.*;

public class Ex01 {

    public static void main(String[] args) {

        int[] numeros = {5, 1, 9, 3, 7};
        int k = 3;

        List<Integer> maiores = pegarMaiores(numeros, k);

        System.out.println("Maiores números: " + maiores);
    }

    public static List<Integer> pegarMaiores(int[] vetor, int quantidade) {

        Arrays.sort(vetor); 

        List<Integer> resultado = new ArrayList<>();


        for (int i = vetor.length - 1; i >= vetor.length - quantidade; i--) {
            resultado.add(vetor[i]);
        }

        return resultado;
    }
}


