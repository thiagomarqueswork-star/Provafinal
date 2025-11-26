package provaFinal;

import java.util.*;

public class Ex02 {

    public static void main(String[] args) {

        List<Integer> lista1 = Arrays.asList(1, 4, 7);
        List<Integer> lista2 = Arrays.asList(2, 5, 8);
        List<Integer> lista3 = Arrays.asList(3, 6, 9);

        List<List<Integer>> todasListas = new ArrayList<>();
        todasListas.add(lista1);
        todasListas.add(lista2);
        todasListas.add(lista3);

        List<Integer> resultado = juntarListas(todasListas);

        System.out.println("Lista final: " + resultado);
    }

    public static List<Integer> juntarListas(List<List<Integer>> listas) {

        List<Integer> resposta = new ArrayList<>();

        for (List<Integer> l : listas) {
            resposta.addAll(l);
        }

        Collections.sort(resposta);

        return resposta;
    }
}

