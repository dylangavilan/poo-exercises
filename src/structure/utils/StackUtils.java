package structure.utils;

import structure.implementations.Stack;

import java.util.Random;

public class StackUtils {
    public static Stack copy(Stack stack) {
        Stack aux = new Stack(); // temporal grande
        int count = 0;

        // Paso 1: vaciar y contar
        while (!stack.isEmpty()) {
            int value = stack.getElement();
            aux.add(value);
            stack.remove();
            count++;
        }

        // ahora sí creás con tamaño exacto
        Stack copy = new Stack();

        // Paso 2: reconstruir
        while (!aux.isEmpty()) {
            int value = aux.getElement();
            aux.remove();

            stack.add(value);
            copy.add(value);
        }

        return copy;
    }

    static public void print(Stack stack){
        Stack copyStack = copy(stack);
        while(!copyStack.isEmpty()){
            System.out.print(copyStack.getElement() + " - ");
            copyStack.remove();
        }
        System.out.println();
    }

    static public void cargar_pila(Stack stack, int cantidad){
        Random rand = new Random();
        for(int i=0; i<cantidad; i++){
            int randomInt = rand.nextInt(200);
            stack.add(randomInt);
        }
    }
}
