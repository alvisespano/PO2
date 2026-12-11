package tinyjdk;

import java.util.Collections;
import java.util.Comparator;


public class ListSortedSet<T> extends ListSet<T> implements SortedSet<T> {

    @Override
    public void add(T e) {
        l.add(e);
        Collections.sort(l);
    }

}
