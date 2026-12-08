package practica_5.restaraunt;

public class HotDish extends Dish {
    private int temperature;

    public HotDish(int temperature) {
        this.temperature = temperature;
    }

    @Override
    public void showCharacteristic() {
        System.out.println("Температура горячего блюда: " + temperature);
    }
}
