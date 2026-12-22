package practica_5.restaurant;

public class Menu {
    private Dish dish;

    public void addDish(Dish dish) {
        this.dish = dish;
        System.out.println("Лог: Добавили блюдо в меню");
    }

    public void showDishDescription() {
        this.dish.showCharacteristic();
        System.out.println("Лог: Вывели описание");
    }
}
