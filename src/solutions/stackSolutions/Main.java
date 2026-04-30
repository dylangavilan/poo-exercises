package solutions.stackSolutions;

import structure.definition.StackTDA;
import structure.implementations.dynamic.DynamicStack;
import structure.implementations.fixed.StaticStack;
import structure.utils.StackUtils;


public class Main {
    public static void main(String[] args) {
        System.out.println("Stack Solutions");
        stack_exercise_13();
    }

    static public void stack_exercise_11(){
        System.out.println("stack_exercise_11");
        StaticStack stack = new StaticStack();

        for(int i = 0; i<10; i++){
            stack.add(i);
        }
        StackTDA copy = StackUtils.copy(stack);

        StackUtils.print(copy);
    }

    /// crear dos pilas dada y modo, elimminar de modo los items que estan en dada
    /// COMPLEJIDAD N*M
    static public void stack_exercise_11_real(){
        StackTDA modo = new DynamicStack();
        StackTDA dada = new DynamicStack();
        StackUtils.cargar_pila(modo, 3);
        StackUtils.cargar_pila(dada, 3);


        StackUtils.print(modo);
        System.out.println();
        StackUtils.print(dada);

        StaticStack aux = new StaticStack();

        while(!modo.isEmpty()){
            int value = modo.getElement();
            boolean isInQueue = false;
            StackTDA temp = StackUtils.copy(dada);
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
        StackTDA valor = new StaticStack();
        StackTDA dada = new StaticStack();
        StackTDA impar = new StaticStack();
        StackTDA par = new StaticStack();

        StackUtils.cargar_pila(dada, 9);
        StackUtils.cargar_pila(valor, 10);

        StackTDA aux = StackUtils.copy(dada);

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
        StackTDA dada = new DynamicStack();
        StackTDA aux = new DynamicStack();

        StackUtils.cargar_pila(dada, 5);
        StackUtils.print(dada);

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
