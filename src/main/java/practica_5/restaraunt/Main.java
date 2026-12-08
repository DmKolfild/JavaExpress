package practica_5.restaraunt;

public class Main {
    /*
    Сущности: меню, блюдо (горячее блюдо, напиток)

    Свойства, действия, связи:
        блюдо - нет свойств
            показать характеристики

        Подтипы блюд (наследование):
            Горячее блюдо - температура
                показать характеристики (показать информацию о температуре)

            Напиток - объем
                показать характеристики (показать информацию об объеме)

        Меню - блюдо
            добавить блюдо
            вывести описание блюда
     */
    public static void main(String[] args) {
        Menu menu = new Menu();

        Drink drink = new Drink(2);
        menu.addDish(drink);
        menu.showDishDescription();

        HotDish hotDish = new HotDish(45);
        menu.addDish(hotDish);
        hotDish.showCharacteristic();
    }
}
