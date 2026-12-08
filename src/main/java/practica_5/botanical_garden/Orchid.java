package practica_5.botanical_garden;

public class Orchid extends Plant {
    @Override
    public void GiveWater() {
        System.out.println("Орхидея обильно опрыскана и полита");
    }

    @Override
    public void GiveLight() {
        System.out.println("Орхидея переставлена в тень");
    }
}
