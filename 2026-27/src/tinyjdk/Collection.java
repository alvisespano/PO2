package tinyjdk;

public interface Collection<E> extends Iterable<E> {
    void add(E e);
    int size();

    default boolean isEmpty() {
        return size() == 0;
    }

    void remove(E e);
    boolean contains(E e);

    void clear();
}
