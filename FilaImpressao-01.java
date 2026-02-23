package model;

import java.util.LinkedList;
import java.util.Queue;

public class FilaImpressao {

    private Queue<Trabalho> fila;

    public FilaImpressao() {
        fila = new LinkedList<>();
    }

    public void adicionarTrabalho(Trabalho trabalho) {
        fila.add(trabalho);
    }

    public Trabalho imprimirProximo() {
        return fila.poll();
    }

    public boolean estaVazia() {
        return fila.isEmpty();
    }

    public void exibirFila() {
        if (fila.isEmpty()) {
            System.out.println("Fila vazia.");
        } else {
            for (Trabalho t : fila) {
                System.out.println(t);
            }
        }
    }
}