package solutions.priorityQueueSolutions;

import structure.implementations.PriorityQueue;
import structure.utils.PriorityQueueUtils;

public class Main {
    public static void main(String[] args) {
        System.out.println("xd");
        exercise_31();
    }

    // eliminar de la cola un elemento con una prioridad especifica

    static void exercise_31(){
        PriorityQueue queue = new PriorityQueue();
        PriorityQueueUtils.cargar_cola(queue, 10);
        PriorityQueueUtils.print(queue);
        int priorityToRemove = 4;

        PriorityQueue aux = new PriorityQueue();

        while(!queue.isEmpty()){
            int priority = queue.getPriority();
            if(priority != priorityToRemove){
                int value = queue.getElement();
                aux.add(value, priority);
            }
            queue.remove();
        }

        PriorityQueueUtils.print(aux);


    }
}
