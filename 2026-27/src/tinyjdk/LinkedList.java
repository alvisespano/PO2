package tinyjdk;

public class LinkedList<T> implements List<T> {
    private Node head;
    private int sz;

    protected class Node {
        T data;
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

    protected Node getNode(int index) {
        if (index < 0 || index >= sz) {
            throw new IndexOutOfBoundsException();
        }
        Node n = head;
        while (index-- > 0) {
            n = n.next;
        }
        return n;
    }


    @Override
    public T get(int index) {
        return getNode(index).data;
    }

    @Override
    public void set(int index, T e) {
        getNode(index).data = e;
    }

    @Override
    public void remove(T e) {
        Node n = head;
        while (n.next != null && !n.next.data.equals(e)) {
            n = n.next;
        }
        if (n.next != null) {
            if (n == head) {
                head = head.next;
            }
            else
                n.next = n.next.next;
            --sz;
        }   // TODO da testare se funziona questa bolgia
    }

    @Override
    public boolean contains(T e) {
        Node n = head;
        while (n != null && !n.data.equals(e)) {
            n = n.next;
        }
        return n != null;   // TODO da testare pure questa
    }

    @Override
    public void clear() {
        head = null;
        sz = 0;
    }

    @Override
    public Iterator<T> iterator() {
/*        return new Iterator<T>() {  // anonymous class
            private int i = 0;

            @Override
            public boolean hasNext() {
                return i < size();
            }

            @Override
            public T next() {
                return get(i++);
            }
        };*/

        return new Iterator<T>() {  // anonymous class
            private Node n = head;

            @Override
            public boolean hasNext() {
                return n != null;
            }

            @Override
            public T next() {
                T r = n.data;
                n = n.next;
                return r;
            }
        };

    }
}
