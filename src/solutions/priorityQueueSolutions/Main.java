package solutions.priorityQueueSolutions;

import structure.implementations.PriorityQueue;
import structure.implementations.Queue;
import structure.utils.PriorityQueueUtils;
import structure.utils.QueueUtils;

public class Main {
    public static void main(String[] args) {
        System.out.println("xd");
        exercise_32();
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
    // dada una cola con prioridades, armar una nueva cola por cada prioridad
    static void exercise_32(){
        PriorityQueue queue = new PriorityQueue();
        PriorityQueueUtils.cargar_cola(queue, 2);
        PriorityQueue priorities = new PriorityQueue();
        PriorityQueue copyQueue = PriorityQueueUtils.copy(queue);
        int index = 0;
        while(!copyQueue.isEmpty()){
            int priority = copyQueue.getPriority();
            PriorityQueue copyPriorities = PriorityQueueUtils.copy(priorities);
            boolean isInQueue = false;

            while(!copyPriorities.isEmpty()){
                int value = copyPriorities.getPriority();
                if(value == priority) isInQueue = true;
                copyPriorities.remove();
            }

            if(!isInQueue){
                priorities.add(index, priority);
                index++;
            }
            copyQueue.remove();
        }

        PriorityQueue[] aux = new PriorityQueue[index];

        for(int i=0; i<index; i++){
            aux[i] = new PriorityQueue();
        }

        while(!queue.isEmpty()){
            int priority = queue.getPriority();

            PriorityQueue copyPriorities = PriorityQueueUtils.copy(priorities);
            while(!copyPriorities.isEmpty()){
                int priorityCopy = copyPriorities.getPriority();
                int positionInCopy = copyPriorities.getElement();
                if(priorityCopy == priority){
                    aux[positionInCopy].add(queue.getElement(), priorityCopy);
                    break;
                }
                copyPriorities.remove();
            }
            queue.remove();
        }
//
        for(int i=0; i<index; i++){
            PriorityQueueUtils.print(aux[i]);
            System.out.println();
            System.out.println();

            System.out.println();

        }
    }

}
