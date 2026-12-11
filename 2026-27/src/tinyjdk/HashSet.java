package tinyjdk;

public class HashSet<T> extends ListSet<T> {

    @Override
    public boolean contains(T t) {
        int h = t.hashCode();
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            T e = it.next();
            if (e.hashCode() == h)
                return true;
        }
        return false;
    }

}
