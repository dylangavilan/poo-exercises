package solutions.stackSolutions;

import structure.implementations.Stack;
import structure.utils.StackUtils;


public class Main {
    public static void main(String[] args) {
        System.out.println("Stack Solutions");
        stack_exercise_13();
    }

    static public void stack_exercise_11(){
        System.out.println("stack_exercise_11");
        Stack stack = new Stack();

        for(int i = 0; i<10; i++){
            stack.add(i);
        }
        Stack copy = StackUtils.copy(stack);

        StackUtils.print(copy);
    }

    /// crear dos pilas dada y modo, elimminar de modo los items que estan en dada
    /// COMPLEJIDAD N*M
    static public void stack_exercise_11_real(){
        Stack modo = new Stack();
        Stack dada = new Stack();
        StackUtils.cargar_pila(modo, 10);
        StackUtils.cargar_pila(dada, 10);


        StackUtils.print(modo);
        System.out.println();
        StackUtils.print(dada);

        Stack aux = new Stack();

        while(!modo.isEmpty()){
            int value = modo.getElement();
            boolean isInQueue = false;
            Stack temp = StackUtils.copy(dada);
            while(!temp.isEmpty()){
                if(temp.getElement() == value){
                    System.out.println("esta en ambos " + temp.getElement());
                    isInQueue = true;
                    temp.remove();
                    break;
                }
                temp.remove();
            }
            if(!isInQueue){
                aux.add(value);
            }
            modo.remove();
        }
        System.out.println();
        StackUtils.print(aux);
    }

    // crear pilas VALOR, DADA, IMPAR, PAR
    // determinar si la cantidad de elementos de la pila dada es par
    // si es par pasar el valor tope de la pila valor a par sino a impar

    static public void stack_exercise_12(){
        System.out.println("stack_exercise_12");
        Stack valor = new Stack();
        Stack dada = new Stack();
        Stack impar = new Stack();
        Stack par = new Stack();

        StackUtils.cargar_pila(dada, 9);
        StackUtils.cargar_pila(valor, 10);

        Stack aux = StackUtils.copy(dada);

        int contador = 0;

        while(!aux.isEmpty()) {
            contador++;
            aux.remove();
        }

        if(contador % 2 == 0){
            System.out.println("DADA ES PAR");
            par.add(valor.getElement());
        } else {
            System.out.println("DADA ES IMPAR");
            impar.add(valor.getElement());
        }

    }


    // crear pila dada
    // pasar el primer elemnto de la pila dada a su ultima posición dejando el resto en su posición natural
    static public void stack_exercise_13(){
        Stack dada = new Stack();
        Stack aux = new Stack();

        StackUtils.cargar_pila(dada, 5);

        int firstValue = dada.getElement();

        dada.remove();

        while (!dada.isEmpty()) {
            aux.add(dada.getElement());
            dada.remove();
        }

        dada.add(firstValue);

        while(!aux.isEmpty()){
            dada.add(aux.getElement());
            aux.remove();
        }

        StackUtils.print(dada);

    }

}
