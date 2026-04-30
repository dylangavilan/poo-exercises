package structure.implementations.fixed;

import structure.definition.PriorityQueueTDA;

public class StaticPriorityQueue implements PriorityQueueTDA {

    private static final int INITIAL_CAPACITY = 1000;

    private int[] values;
    private int[] priorities;
    private int size;

    public StaticPriorityQueue() {
        this.values = new int[INITIAL_CAPACITY];
        this.priorities = new int[INITIAL_CAPACITY];
        this.size = 0;
    }

    @Override
    public void add(int value, int priority) {
        int i = size - 1;

        // Mantiene la cola ordenada de mayor a menor prioridad.
        // Si la prioridad es igual, el nuevo elemento queda detras (FIFO entre iguales).
        while (i >= 0 && priorities[i] < priority) {
            values[i + 1] = values[i];
            priorities[i + 1] = priorities[i];
            i--;
        }

        values[i + 1] = value;
        priorities[i + 1] = priority;
        size++;
    }

    @Override
    public int getElement() {
        if (isEmpty()) {
            throw new IllegalStateException("Priority queue is empty");
        }
        return values[0];
    }

    @Override
    public int getPriority() {
        if (isEmpty()) {
            throw new IllegalStateException("Priority queue is empty");
        }
        return priorities[0];
    }

    @Override
    public void remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Priority queue is empty");
        }

        // Corrimiento a izquierda para eliminar el elemento frontal.
        for (int i = 1; i < size; i++) {
            values[i - 1] = values[i];
            priorities[i - 1] = priorities[i];
        }

        size--;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}