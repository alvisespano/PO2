import java.util.*;



public class Test {

    public static <E> void printAll(Iterable<E> c) {
        Iterator<E> it = c.iterator();
        while (it.hasNext()) {
            E n = it.next();
            System.out.println(n);
        }
    }


    public static void main(String[] args) {
        Collection<Integer> a = new ArrayList<>();
        a.add(23);
        a.add(45);
        a.add(11);

        printAll(a);
    }
}
