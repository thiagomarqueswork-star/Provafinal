package provaFinal;

import java.util.*;

public class Ex05 {

    public static void main(String[] args) {

        Mediana mediana = new Mediana();

        mediana.adicionar(5);
        mediana.adicionar(1);
        mediana.adicionar(9);
        mediana.adicionar(3);

        System.out.println("Mediana: " + mediana.calcular());
    }
}

class Mediana {

    private List<Integer> lista = new ArrayList<>();

    public void adicionar(int num) {
        lista.add(num);
    }

    public double calcular() {

        Collections.sort(lista);

        int tamanho = lista.size();

        if (tamanho == 0) return 0;

       
        if (tamanho % 2 == 1) {
            return lista.get(tamanho / 2);
        }

      
        int n1 = lista.get((tamanho / 2) - 1);
        int n2 = lista.get(tamanho / 2);

        return (n1 + n2) / 2.0;
    }
}
