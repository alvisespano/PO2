package tinyjdk;

public interface List<E> extends Collection<E> {
    E get(int index);
    void set(int index, E e);
}
