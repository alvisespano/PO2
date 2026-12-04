
public class Zoo {

    public static class Animal {
        protected int weight;

        public Animal(int weight) {
            this.weight = weight;
        }

        public void eat(Animal a) {
            this.weight += a.weight;
        }
    }

    public static class Dog extends Animal {
        private boolean pedegree;

        public Dog(int weight, boolean pedegree) {
            super(weight);
            this.pedegree = pedegree;
        }

        @Override
        public void eat(Animal a) {
            this.weight += a.weight * (pedegree ? 2 : 3);
        }
    }

    public static Animal make() {
        if (Math.random() < 0.5)
            return new Dog(3, true);
        else
            return new Animal(10);
    }

    public static void main(String[] args) {
        Animal fido = new Animal(10);
        Dog pepe = new Dog(50, false);
        Animal kratos = make();
        fido.eat(pepe);
        pepe.eat(fido);
        kratos.eat(pepe);
    }
}