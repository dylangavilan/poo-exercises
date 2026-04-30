package structure.implementations.fixed;

import structure.definition.QueueTDA;

public class StaticQueue implements QueueTDA {
    private int[] queue;
    private int head; // próximo a salir
    private int tail; // próximo a insertar
    private int size; // cantidad actual de elementos

    public StaticQueue() {
        this.queue = new int[1000];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    @Override
    public int getElement() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return queue[head];
    }

    @Override
    public void add(int value) {
        queue[tail] = value;
        tail = (tail + 1) % queue.length;
        size++;
    }

    @Override
    public void remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        head = (head + 1) % queue.length;
        size--;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}