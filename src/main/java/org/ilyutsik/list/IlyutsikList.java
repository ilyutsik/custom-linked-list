package org.ilyutsik.list;

public class IlyutsikList<T> {

    private Node<T> first;

    public IlyutsikList() {
        first = null;
    }

    public Integer size() {
        Integer counter = 0;
        Node<T> node = first;
        while (node != null) {
            counter++;
            node = node.getNext();
        }
        return counter;
    }

    public void addLast(T value) {
        Node<T> newNode = new Node<>(value);
        if (first == null) {
            first = newNode;
            return;
        }
        Node<T> lastNode = lastNode();
        lastNode.setNext(newNode);
        newNode.setLast(lastNode);
        newNode.setNext(null);
    }

    public void addFirst(T value) {
        Node<T> newNode = new Node<>(value);
        if (first == null) {
            first = newNode;
            return;
        }
        first.setLast(newNode);
        newNode.setNext(first);
        first = newNode;

    }

    public void add(T value, Integer index) {
        if (index == 0) {
            addFirst(value);
            return;
        }
        Node<T> shiftNode = node(index);
        Node<T> last = shiftNode.getLast();
        Node<T> newNode = new Node<>(value);
        newNode.setLast(last);
        last.setNext(newNode);
        shiftNode.setLast(newNode);
        newNode.setNext(shiftNode);
    }

    public T getFirst() {
        return first.getValue();
    }

    public T getLast() {
        return lastNode().getValue();
    }

    public T get(Integer index) {
        return node(index).getValue();
    }

    public T removeFirst() {
        T value = first.getValue();
        Node<T> secondNode = first.getNext();
        first.setNext(null);
        secondNode.setLast(null);
        first = secondNode;
        return value;
    }

    public T removeLast() {
        T value = getLast();
        Node<T> preLast = lastNode().getLast();
        preLast.setNext(null);
        return value;
    }

    public T remove(Integer index) {
        Node<T> target = node(index);
        T value = target.getValue();
        Node<T> last = target.getLast();
        Node<T> next = target.getNext();
        last.setNext(next);
        next.setLast(last);
        return value;
    }

    private Node<T> lastNode() {
        Node<T> node = first;
        while (node.getNext() != null) {
            node = node.getNext();
        }
        return node;
    }

    private Node<T> node(Integer index) {
        Node<T> node = first;
        while (index != 0) {
            node = node.getNext();
            if (node == null) {
                throw new IndexOutOfBoundsException();
            }
            index--;
        }
        return node;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> node = first;
        while (node != null) {
            sb.append(node.getValue());
            if (node.getNext() != null) {
                sb.append(", ");
            }
            node = node.getNext();

        }
        sb.append("]");
        return sb.toString();
    }

}
