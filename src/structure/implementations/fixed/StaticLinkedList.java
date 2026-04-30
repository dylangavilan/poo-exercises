package structure.implementations.fixed;

import structure.definition.LinkedListTDA;
import structure.implementations.Node;

public class StaticLinkedList implements LinkedListTDA {
    Node head;
    public StaticLinkedList(int nodeValue) {
        this.head = new Node(nodeValue);
    }

    @Override
    public void add(int value) {
        Node current = this.head;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(new Node(value));
    }

    public void read(){
        Node current = this.head;
        while(current != null) {
            System.out.println(current.getValue());
            current = current.getNext();
        }
    }

    @Override
    public void insert(int index, int value) {
        if(this.size() < index){
            System.out.println("Se puede insertar dentro de los rangos de la lista");
            return;
        };
        Node newNode = new Node(value);

        if (index == 0) {
            newNode.setNext(head);
            head = newNode;
            return;
        }

        Node current = this.head;

        for(int i = 0; i < index-1; i++){
            current = current.getNext();
        }
        Node aux = current.getNext();
        current.setNext(newNode);
        newNode.setNext(aux);
    }

    @Override
    public void remove(int index) {
        if(this.size() < index){
            System.out.println("Se puede remover dentro de los rangos de la lista");
            return;
        };

        Node current = this.head;

        if(index == 0){
            this.head = current.getNext();
        }

        for(int i = 0; i < index-1; i++){
            current = current.getNext();
        }

        current.setNext(current.getNext().getNext());
    }

    @Override
    public int get(int index) {
        Node current = this.head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current.getValue();
    }

    @Override
    public int size() {
        int counter = 0;
        Node current = this.head;
        while (current != null) {
            counter = counter + 1 ;
            current = current.getNext();
        }
        return counter;
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
}
