package tinyjdk;

public class ArrayList<E> implements List<E> {
    private E[] data;
    private int pos = 0;

    public ArrayList() {
        data = (E[]) new Object[10];
    }

    @Override
    public void clear() {
        data = (E[]) new Object[10];
        pos = 0;
    }

    @Override
    public int size() {
        return pos;
    }

    @Override
    public void add(E e) {
        if (pos == data.length) {
            E[] newData = (E[]) new Object[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
        data[pos++] = e;
    }

    @Override
    public E get(int index) {
        if (index < 0 || index >= pos) {
            throw new IndexOutOfBoundsException();
        }
        return data[index];
    }

    @Override
    public void set(int index, E e) {
        if (index < 0 || index >= pos) {
            throw new IndexOutOfBoundsException();
        }
        data[index] = e;
    }


    @Override
    public void remove(E e) {
        for (int i = 0; i < pos; i++) {
            if (data[i].equals(e)) {
                for (int j = i + 1; j < pos; j++) {
                    data[j - 1] = data[j];
                }
                --pos;
            }
        }
    }

    @Override
    public boolean contains(E e) {
        for (int i = 0; i < pos; i++) {
            if (data[i].equals(e))
                return true;
        }
        return false;
    }

    private class MyIterator implements Iterator<E> {
        private int i = 0;

        @Override
        public boolean hasNext() {
            return i < size();
        }

        @Override
        public E next() {
            return get(i++);
        }
    }

    private static class StaticMyIterator<T> implements Iterator<T> {
        private int i = 0;
        private List<T> a;

        public StaticMyIterator(List<T> a) {
            this.a = a;
        }

        @Override
        public boolean hasNext() {
            return i < a.size();
        }

        @Override
        public T next() {
            return a.get(i++);
        }
    }


    @Override
    public Iterator<E> iterator() {
        //return new ListIterator<>(this);    // global
        //return new StaticMyIterator<E>(this); // nested static
//        return new MyIterator();    // nested non-static

        return new Iterator<E>() {  // anonymous class
            private int i = 0;

            @Override
            public boolean hasNext() {
                return i < size();
            }

            @Override
            public E next() {
                return get(i++);
            }
        };

    }
}
