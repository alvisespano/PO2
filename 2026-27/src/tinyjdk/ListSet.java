package tinyjdk;

public class ListSet<T> implements Set<T> {
    private List<T> l = new ArrayList<>();

    @Override
    public void add(T e) {
        if (!l.contains(e))
            l.add(e);
    }

    @Override
    public int size() {
        return l.size();
    }

    @Override
    public void remove(T t) {
        l.remove(t);
    }

    @Override
    public boolean contains(T t) {
        return l.contains(t);
    }

    @Override
    public void clear() {
        l.clear();
    }

    @Override
    public Iterator<T> iterator() {
        return l.iterator();
    }
}
