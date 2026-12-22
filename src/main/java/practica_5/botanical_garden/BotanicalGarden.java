package practica_5.botanical_garden;

public class BotanicalGarden {
    private Plant plant;

    public void addPlant(Plant plant) {
        this.plant = plant;
        System.out.println("Лог: растение добавлено в ботанический сад");
    }

    public void takeCare() {
        this.plant.giveWater();
        this.plant.giveLight();
        System.out.println("Лог: растение получило уход");
    }
}
