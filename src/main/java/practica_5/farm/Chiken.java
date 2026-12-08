package practica_5.farm;

public class Chiken extends FarmAnimal {
    @Override
    public void GainFarmProducts() {
        System.out.println("Курица снесла яйца");
    }

    @Override
    public void Care() {
        System.out.println("Курица накормлена зерном");
    }
}
