package structure.implementations;

public class Node {
    Node next = null;
    int value;
    public Node(int value) {
        this.value = value;
    }

    public Node getNext() {
        return this.next;
    }

    public void setNext(Node next) {
        this.next = next;
    }
    public int getValue() {
        return this.value;
    }
}
