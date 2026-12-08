package practica_5.farm;

public class Farm {
    private FarmAnimal farmAnimal;

    public void addFarmAnimal(FarmAnimal farmAnimal) {
        this.farmAnimal = farmAnimal;
        System.out.println("Лог: фермерское животное добавлено на ферму");
    }

    public void gainFarmProducts() {
        this.farmAnimal.GainFarmProducts();
        System.out.println("Лог: продукция с фермы получена");
    }

    public void takeCare() {
        this.farmAnimal.Care();
        System.out.println("Лог: уход за животным произведен");
    }
}
