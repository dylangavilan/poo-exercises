package solutions.priorityQueueSolutions;

import structure.implementations.fixed.StaticPriorityQueue;
import structure.utils.PriorityQueueUtils;

public class Main {
    public static void main(String[] args) {
        System.out.println("xd");
        exercise_32();
    }

    // eliminar de la cola un elemento con una prioridad especifica

    static void exercise_31(){
        StaticPriorityQueue queue = new StaticPriorityQueue();
        PriorityQueueUtils.cargar_cola(queue, 10);
        PriorityQueueUtils.print(queue);
        int priorityToRemove = 4;

        StaticPriorityQueue aux = new StaticPriorityQueue();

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
        StaticPriorityQueue queue = new StaticPriorityQueue();
        PriorityQueueUtils.cargar_cola(queue, 2);
        StaticPriorityQueue priorities = new StaticPriorityQueue();
        StaticPriorityQueue copyQueue = PriorityQueueUtils.copy(queue);
        int index = 0;

        //  (1,2) (1,2) (1,3,)
        // (indice,2),(indice,3) priorities
        while(!copyQueue.isEmpty()){
            int priority = copyQueue.getPriority();
            StaticPriorityQueue copyPriorities = PriorityQueueUtils.copy(priorities);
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

        StaticPriorityQueue[] aux = new StaticPriorityQueue[index];

        for(int i=0; i<index; i++){
            aux[i] = new StaticPriorityQueue();
        }

        while(!queue.isEmpty()){ //O(N2*M)
            int priority = queue.getPriority();

            StaticPriorityQueue copyPriorities = PriorityQueueUtils.copy(priorities);
            // (indice,2),(indice,3) priorities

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
    }

}
