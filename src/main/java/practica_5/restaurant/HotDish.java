package practica_5.restaurant;

public class HotDish extends Dish {
    private final int temperature;

    public HotDish(int temperature) {
        this.temperature = temperature;
    }

    @Override
    public void showCharacteristic() {
        System.out.println("Температура горячего блюда: " + temperature);
    }
}
