package java;
import java.util.LinkedList;

public class Fila {
    private LinkedList <Integer> itens;

    public Fila() {
        itens = new LinkedList<>();
    }
    public void enqueue(int item) {
        itens.addLast(item);
    }
    public Integer dequeue() {
        if (!isEmpty()) {
            return itens.removeFirst();
        }
        return null;
    }
    public Integer front() {
        if (!isEmpty()) {
            return itens.getFirst();
        }
        return null;
    }
    public boolean isEmpty() {
        return itens.isEmpty();
    }
    public static void main(String[] args) {
        Fila f = new Fila();
        f.enqueue(04);
        f.enqueue(03);

        System.out.println("Primeiro:" + f.front());
        System.out.println("Removido:" + f.dequeue());
        System.out.println("Está vazia?" + f.isEmpty());
    }
}

