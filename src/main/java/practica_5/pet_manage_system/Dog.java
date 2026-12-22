package practica_5.pet_manage_system;

public class Dog extends Pet implements Walkable {
    @Override
    public void eat() {
        System.out.println("Собака кушает сухой корм");
    }

    @Override
    public void walk() {
        System.out.println("Собака гуляет");
    }
}
