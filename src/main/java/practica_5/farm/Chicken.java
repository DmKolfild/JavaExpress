package practica_5.farm;

public class Chicken extends FarmAnimal {
    @Override
    public void gainFarmProducts() {
        System.out.println("Курица снесла яйца");
    }

    @Override
    public void care() {
        System.out.println("Курица накормлена зерном");
    }
}
