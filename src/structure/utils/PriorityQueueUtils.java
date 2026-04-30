package structure.utils;

import structure.implementations.PriorityQueue;

import java.util.Random;

public class PriorityQueueUtils {
    public void main(String[] args) {

    }
    // cola 1 2 3 4 5
    // cola 2 3 4 5
    static public PriorityQueue copy(PriorityQueue queue) {
        PriorityQueue aux = new PriorityQueue();
        PriorityQueue aux2 = new PriorityQueue();

        while (!queue.isEmpty()) {
            aux.add(queue.getElement(), queue.getPriority());
            aux2.add(queue.getElement(), queue.getPriority());
            queue.remove();
        }
        while (!aux2.isEmpty()) {
            queue.add(aux2.getElement(), aux2.getPriority());
            aux2.remove();
        }
        return aux;
    }

    static public void cargar_cola(PriorityQueue queue, int cantidad) {
        Random rand = new Random();
        for(int i = 0; i < cantidad; i++){
            queue.add(rand.nextInt(10), rand.nextInt(5));
        };
    }

    static public void print(PriorityQueue queue) {
        PriorityQueue aux = copy(queue);
        PriorityQueue aux2 = copy(queue);

        System.out.println("Values");
        while(!aux.isEmpty()) {
            System.out.print(aux.getElement() + " - ");
            aux.remove();
        }
        System.out.println();

        System.out.println("Prioridades");

        while(!aux2.isEmpty()) {
            System.out.print(aux2.getPriority() + " - ");
            aux2.remove();
        }
    }
}
