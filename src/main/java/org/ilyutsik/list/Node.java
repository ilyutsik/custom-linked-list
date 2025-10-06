package org.ilyutsik.list;

public class Node<T> {

    private T value;

    private Node<T> last;

    private Node<T> next;

    public Node() {
    }

    public Node(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public Node<T> getLast() {
        return last;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setLast(Node<T> last) {
        this.last = last;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public void setValue(T value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

}
