package solutions.queueSolutions;


import structure.implementations.Queue;
import structure.utils.QueueUtils;

public class Main {
    public static void main(String[] args) {
        queue_exercise_21();
        queue_exercise_22();
    }

    // pasar primer elemento de la cola al final
    // 1 2 3 4 5
    // 2 3 4 5 1
    static public void queue_exercise_21() {
        Queue queue = new Queue();
        Queue auxQueue = new Queue();
        QueueUtils.cargar_cola(queue, 5);
        QueueUtils.print(queue);

        int firstValue = queue.getElement();

        queue.remove();

        while(!queue.isEmpty()){
            auxQueue.add(queue.getElement());
            queue.remove();
        }

        auxQueue.add(firstValue);

        QueueUtils.print(auxQueue);
    }

    // dada dos colas, crear una nueva intercalando sus valores
    static public void queue_exercise_22() {
        Queue queue1 = new Queue();
        Queue queue2 = new Queue();
        Queue newQueue = new Queue();

        QueueUtils.cargar_cola(queue1, 5);
        QueueUtils.cargar_cola(queue2, 10);

        while (!queue1.isEmpty() || !queue2.isEmpty()) {
            if(!queue1.isEmpty()){
                newQueue.add(queue1.getElement());
                queue1.remove();
            }
            if(!queue2.isEmpty()){
                newQueue.add(queue2.getElement());
                queue2.remove();
            }
        }

        QueueUtils.print(newQueue);

    }
}
