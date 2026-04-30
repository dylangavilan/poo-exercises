package solutions.dynamicChecks;

import structure.implementations.dynamic.DynamicPriorityQueue;
import structure.implementations.dynamic.DynamicQueue;
import structure.implementations.dynamic.DynamicStack;

public class Main {
    public static void main(String[] args) {
        checkStackExercise13Style();
        checkQueueExercise21Style();
        checkPriorityQueueExercise31Style();
        System.out.println("Dynamic checks OK");
    }

    private static void checkStackExercise13Style() {
        DynamicStack dada = new DynamicStack();
        DynamicStack aux = new DynamicStack();

        for (int i = 1; i <= 5; i++) {
            dada.add(i);
        }

        int firstValue = dada.getElement();
        dada.remove();

        while (!dada.isEmpty()) {
            aux.add(dada.getElement());
            dada.remove();
        }

        dada.add(firstValue);

        while (!aux.isEmpty()) {
            dada.add(aux.getElement());
            aux.remove();
        }

        while (!dada.isEmpty()) {
            dada.remove();
        }
    }

    private static void checkQueueExercise21Style() {
        DynamicQueue queue = new DynamicQueue();
        DynamicQueue auxQueue = new DynamicQueue();

        for (int i = 1; i <= 5; i++) {
            queue.add(i);
        }

        int firstValue = queue.getElement();
        queue.remove();

        while (!queue.isEmpty()) {
            auxQueue.add(queue.getElement());
            queue.remove();
        }

        auxQueue.add(firstValue);

        while (!auxQueue.isEmpty()) {
            auxQueue.remove();
        }
    }

    private static void checkPriorityQueueExercise31Style() {
        DynamicPriorityQueue queue = new DynamicPriorityQueue();
        int priorityToRemove = 4;

        queue.add(10, 3);
        queue.add(20, 4);
        queue.add(30, 1);
        queue.add(40, 4);
        queue.add(50, 2);

        DynamicPriorityQueue aux = new DynamicPriorityQueue();

        while (!queue.isEmpty()) {
            int priority = queue.getPriority();
            if (priority != priorityToRemove) {
                int value = queue.getElement();
                aux.add(value, priority);
            }
            queue.remove();
        }

        while (!aux.isEmpty()) {
            if (aux.getPriority() == priorityToRemove) {
                throw new IllegalStateException("Priority filter failed");
            }
            aux.remove();
        }
    }
}
