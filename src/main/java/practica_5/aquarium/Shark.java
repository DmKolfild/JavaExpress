package practica_5.aquarium;

public class Shark extends SeaCreature implements Swimmable {
    @Override
    public void swim() {
        System.out.println("Акула агрессивно плывет");
    }
}
