package practica_5.restaraunt;

public class Drink extends Dish {
    private int volume;

    public Drink(int volume) {
        this.volume = volume;
    }

    @Override
    public void showCharacteristic() {
        System.out.println("Объем напитка: " + volume);
    }
}
