package structure.utils;

import structure.definition.QueueTDA;
import structure.definition.StackTDA;
import structure.implementations.dynamic.DynamicQueue;
import structure.implementations.fixed.StaticQueue;

import java.util.Random;


// QUEUE ES FIFO
public class QueueUtils {
    public static QueueTDA copy(QueueTDA queue){
        QueueTDA copyQueue = getQueue(queue);
        QueueTDA auxQueue = getQueue(queue);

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

    public static void print(QueueTDA queue){
        QueueTDA copyQueue = copy(queue);

        while(!copyQueue.isEmpty()){
            System.out.print(copyQueue.getElement() + "-");
            copyQueue.remove();
        }
        System.out.println();
    }

    static public void cargar_cola(QueueTDA queue, int cantidad){
        Random rand = new Random();
        for(int i=0; i<cantidad; i++){
            int randomInt = rand.nextInt(200);
            queue.add(randomInt);
        }
    }

    static private QueueTDA getQueue(QueueTDA queue) {
        if(queue instanceof StaticQueue){
            return new StaticQueue();
        } else return new DynamicQueue();
    }
}
