package structure.implementations.dynamic;

import structure.definition.QueueTDA;
import structure.implementations.Node;

public class DynamicQueue implements QueueTDA {
    private Node head;
    private Node tail;

    @Override
    public int getElement() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return head.getValue();
    }

    @Override
    public void add(int value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            return;
        }
        tail.setNext(newNode);
        tail = newNode;
    }

    @Override
    public void remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        head = head.getNext();
        if (head == null) {
            tail = null;
        }
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }
}
