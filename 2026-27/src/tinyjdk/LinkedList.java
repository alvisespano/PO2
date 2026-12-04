package tinyjdk;

public class LinkedList<T> implements List<T> {
    private Node head;
    private int sz;

    private class Node {
        final T data;
        Node next;

        Node(T data, Node next) {
            this.data = data;
            this.next = next;
        }

        Node(T data) {
            this(data, null);
        }
    }

    public LinkedList() {
        head = null;
        sz = 0;
    }

    @Override
    public void add(T e) {
        if (head == null) {
            head = new Node(e);
        }
        else {
            Node n = head;
            while (n.next != null) {
                n = n.next;
            }
            n.next = new Node(e);
        }
        ++sz;
    }

    @Override
    public int size() {
        return sz;
    }


    @Override
    public T get(int index) {
        return null;
    }

    @Override
    public void set(int index, T t) {

    }

    @Override
    public void remove(T t) {

    }

    @Override
    public boolean contains(T t) {
        return false;
    }

    @Override
    public void clear() {
        head = null;
        sz = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }
}
