package structure.utils;

import structure.implementations.Queue;

import java.util.Random;


// QUEUE ES FIFO
public class QueueUtils {
    public static Queue copy(Queue queue){
        Queue copyQueue = new Queue();
        Queue auxQueue = new Queue();

        // 4 3 2 1
        // remove -> 3 2 1
        while(!queue.isEmpty()){
            auxQueue.add(queue.getElement());
            queue.remove();
        }

        while(!auxQueue.isEmpty()){
            queue.add(auxQueue.getElement());
            copyQueue.add(auxQueue.getElement());
            auxQueue.remove();
        }
        return copyQueue;
    };

    public static void print(Queue queue){
        Queue copyQueue = copy(queue);
        while(!copyQueue.isEmpty()){
            System.out.print(copyQueue.getElement() + "-");
            copyQueue.remove();
        }
        System.out.println();
    }

    static public void cargar_cola(Queue queue, int cantidad){
        Random rand = new Random();
        for(int i=0; i<cantidad; i++){
            int randomInt = rand.nextInt(200);
            queue.add(randomInt);
        }
    }
}
