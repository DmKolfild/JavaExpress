package practica_5.zoo;

public class Elephant extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Слон трубит");
    }

    @Override
    public void move() {
        System.out.println("Слон идет");
    }
}
