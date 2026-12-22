package practica_5.restaurant;

public class Drink extends Dish {
    private final int volume;

    public Drink(int volume) {
        this.volume = volume;
    }

    @Override
    public void showCharacteristic() {
        System.out.println("Объем напитка: " + volume);
    }
}
