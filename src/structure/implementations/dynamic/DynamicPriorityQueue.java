package structure.implementations.dynamic;

import structure.definition.PriorityQueueTDA;

public class DynamicPriorityQueue implements PriorityQueueTDA {

    private static class PriorityNode {
        private final int value;
        private final int priority;
        private PriorityNode next;

        private PriorityNode(int value, int priority) {
            this.value = value;
            this.priority = priority;
        }
    }

    private PriorityNode head;

    @Override
    public int getElement() {
        if (isEmpty()) {
            throw new IllegalStateException("Priority queue is empty");
        }
        return head.value;
    }

    @Override
    public int getPriority() {
        if (isEmpty()) {
            throw new IllegalStateException("Priority queue is empty");
        }
        return head.priority;
    }

    @Override
    public void add(int value, int priority) {
        PriorityNode newNode = new PriorityNode(value, priority);

        if (head == null || head.priority < priority) {
            newNode.next = head;
            head = newNode;
            return;
        }

        PriorityNode current = head;
        while (current.next != null && current.next.priority >= priority) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    @Override
    public void remove() {
        if (isEmpty()) {
            throw new IllegalStateException("Priority queue is empty");
        }
        head = head.next;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }
}
