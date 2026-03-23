package java;
import java.util.ArrayList;

public class pilha {
    private ArrayList<Integer> itens;

    public pilha() {
        itens = new ArrayList<>();
    }
    public void push(int item) {
        itens.add(item);
    }
    public Integer pop() {
        if (!isEmpty()) {
            return itens.remove(itens.size()-1);
        }
        return null;
    }
    public Integer peek() {
        if (!isEmpty()) {
            return itens.get(itens.size()-1);
        }
        return null;
    }
    public boolean isEmpty() {
        return itens.isEmpty();
    }
    public static void main(String[] args) {
        pilha p = new pilha();
        p.push(10);
        p.push(20);

        System.out.println("Topo:" + p.peek());
        System.out.println("Removido:" + p.pop());
        System.out.println("Está vazia?" + p.isEmpty());
    }
}
