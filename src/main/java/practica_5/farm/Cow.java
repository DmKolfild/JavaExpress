package practica_5.farm;

public class Cow extends FarmAnimal {
    @Override
    public void gainFarmProducts() {
        System.out.println("Корова дала молоко");
    }

    @Override
    public void care() {
        System.out.println("Корова выпасена");
    }
}
