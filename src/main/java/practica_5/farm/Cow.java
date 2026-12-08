package practica_5.farm;

public class Cow extends FarmAnimal {
    @Override
    public void GainFarmProducts() {
        System.out.println("Корова дала молоко");
    }

    @Override
    public void Care() {
        System.out.println("Корова выпасена");
    }
}
