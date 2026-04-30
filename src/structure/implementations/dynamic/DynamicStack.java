package structure.implementations.dynamic;

import structure.definition.StackTDA;
import structure.implementations.Node;

public class DynamicStack implements StackTDA {
    private Node head;

    @Override
    public int getElement() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return head.getValue();
    }

    @Override
    public void add(int value) {
        Node newNode = new Node(value);
        newNode.setNext(head);
        head = newNode;
    }

    @Override
    public void remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        head = head.getNext();
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }
}
