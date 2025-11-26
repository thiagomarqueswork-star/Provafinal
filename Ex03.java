package provaFinal;

import java.util.*;

public class Ex03 {

    public static void main(String[] args) {

        FilaPrioridade fila = new FilaPrioridade();

        fila.adicionar(5);
        fila.adicionar(1);
        fila.adicionar(9);
        fila.adicionar(3);

        System.out.println("Menor: " + fila.pegarMenor());
        System.out.println("Maior: " + fila.pegarMaior());

        System.out.println("Remove menor: " + fila.removerMenor());
        System.out.println("Remove maior: " + fila.removerMaior());
    }
}

class FilaPrioridade {

    private List<Integer> numeros = new ArrayList<>();

    public void adicionar(int valor) {
        numeros.add(valor);
        Collections.sort(numeros);
    }

    public Integer pegarMenor() {
        if (numeros.isEmpty()) return null;
        return numeros.get(0);
    }

    public Integer pegarMaior() {
        if (numeros.isEmpty()) return null;
        return numeros.get(numeros.size() - 1);
    }

    public Integer removerMenor() {
        if (numeros.isEmpty()) return null;
        return numeros.remove(0);
    }

    public Integer removerMaior() {
        if (numeros.isEmpty()) return null;
        return numeros.remove(numeros.size() - 1);
    }
}

