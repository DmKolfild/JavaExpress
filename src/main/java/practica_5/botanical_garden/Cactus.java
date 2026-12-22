package practica_5.botanical_garden;

public class Cactus extends Plant {
    @Override
    public void giveWater() {
        System.out.println("Кактус полит двумя каплями воды");
    }

    @Override
    public void giveLight() {
        System.out.println("Кактус переставлен на солнце");
    }
}
