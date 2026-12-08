package practica_5.botanical_garden;

import practica_5.farm.FarmAnimal;

public class BotanicalGarden {
    private Plant plant;

    public void addPlant(Plant plant) {
        this.plant = plant;
        System.out.println("Лог: растение добавлено в ботанический сад");
    }

    public void takeCare() {
        this.plant.GiveWater();
        this.plant.GiveLight();
        System.out.println("Лог: растение получило уход");
    }
}
