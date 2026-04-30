package structure.utils;

import structure.definition.StackTDA;
import structure.implementations.dynamic.DynamicStack;
import structure.implementations.fixed.StaticStack;

import java.util.Random;

public class StackUtils {
    public static StackTDA copy(StackTDA stack) {
        StackTDA aux = getNewStack(stack);

        while (!stack.isEmpty()) {
            int value = stack.getElement();
            aux.add(value);
            stack.remove();
        }

        StackTDA copy = getNewStack(stack);

        while (!aux.isEmpty()) {
            int value = aux.getElement();
            aux.remove();

            stack.add(value);
            copy.add(value);
        }

        return copy;
    }

    static public void print(StackTDA stack){
        StackTDA copyStack = copy(stack);
        while(!copyStack.isEmpty()){
            System.out.print(copyStack.getElement() + " - ");
            copyStack.remove();
        }
        System.out.println();
    }

    static public void cargar_pila(StackTDA stack, int cantidad){
        Random rand = new Random();
        for(int i=0; i<cantidad; i++){
            int randomInt = rand.nextInt(5);
            stack.add(randomInt);
        }
    }

    static public StackTDA getNewStack(StackTDA stack) {
        if(stack instanceof StaticStack) {
            return new StaticStack();
        } else if(stack instanceof DynamicStack) {
            return new DynamicStack();
        } else {
            throw new IllegalArgumentException("Stack type not supported");
        }
    }

}
