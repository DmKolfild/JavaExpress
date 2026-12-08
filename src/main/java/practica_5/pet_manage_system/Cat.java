package practica_5.pet_manage_system;

public class Cat extends Pet implements Playable {
    @Override
    public void eat() {
        System.out.println("Кошка кушает влажный корм");
    }

    @Override
    public void play() {
        System.out.println("Кошка играет");
    }
}
