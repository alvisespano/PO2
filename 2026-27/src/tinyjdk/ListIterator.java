package tinyjdk;

public class ListIterator<E> implements Iterator<E> {
    private int i = 0;
    private List<E> a;

    public ListIterator(List<E> a) {
        this.a = a;
    }

    @Override
    public boolean hasNext() {
        return i < a.size();
    }

    @Override
    public E next() {
        return a.get(i++);
    }
}
