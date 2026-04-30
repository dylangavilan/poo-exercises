package structure.implementations.fixed;

import structure.definition.StackTDA;
 // funciona bajo el principio LIFO (Last In, First Out - Último en entrar, Primero en salir),
 // donde todas las inserciones y eliminaciones se realizan por un solo extremo denominado "tope" o "cabeza".
public class StaticStack implements StackTDA {
    int headIndex = 0;
    int[] stack;

     public StaticStack() {
         this.stack = new int[1000];
     }

 
    @Override
    public int getElement() {
        return this.stack[this.headIndex - 1];
    };

    @Override
    public void add(int value) {
        if(this.headIndex == this.stack.length - 1) {
            throw new StackOverflowError();
        }
        this.stack[headIndex] = value;
        this.headIndex++;
    }

    @Override
    public void remove() {
        if(this.headIndex == 0) return;
        this.headIndex--;
    }

    @Override
    public boolean isEmpty() {
        return this.headIndex == 0;
    }
}
