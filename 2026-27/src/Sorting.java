

import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class Sorting {

/*    interface Comparator<T> {
        int compare(T a, T b);
    }*/

    static class Person implements Comparable<Person> {
        private String name;
        private int age;
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public int compareTo(Person p) {
            return age - p.age;
        }
    }

    static class Student extends Person {
        private int matricola;
        public Student(String name, int age, int matricola) {
            super(name, age);
            this.matricola = matricola;
        }

        @Override
        public int compareTo(Person s) {
            if (s instanceof Student) {
                 return matricola - ((Student) s).matricola;
            }
            else return super.compareTo(s);
        }
    }

    static <T extends Comparable<? super T>> void sort(List<T> l) {}

    static <T> void sort(List<T> l, Comparator<? super T> c) {}

    public static void main(String[] args) {
        {
            List<Person> l = List.of(new Person("John", 34), new Person("Jane", 56));

            Collections.sort(l);
        }
        {
            List<Integer> l = List.of(56, 78, 234, 356, 34, 5, 356);

            Comparator<Integer> cmp = new Comparator<Integer>() {
                @Override
                public int compare(Integer a, Integer b) {
                    return b - a;
                }
            };
            Collections.sort(l, cmp);
        }
        {
            List<Person> l = List.of(new Person("John", 34), new Person("Jane", 56));

            Collections.sort(l, new Comparator<Person>() {
                @Override
                public int compare(Person a, Person b) {
                    return a.name.length() - b.name.length();
                }
            });
        }
    }

}
