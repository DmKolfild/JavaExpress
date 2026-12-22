package practica_5.farm;

public class Main {
    /*
    Сущности: ферма, фермерское животное (коровар, курица)

    Свойства, действия, связи:
        фермерское животное: нет свойств
            дать продукцию
            уход

        Подтипы фермерского животного (наследование):
            Корова: нет свойств
                дать продукцию (дать молоко)
                уход (выпас коровы)
            Курица: нет свойств
                дать продукцию (нести яйца)
                уход (накормить зерном)

        ферма: фермерское животное
            добавить животное
            произвести уход
            получить продукцию
     */
    public static void main(String[] args) {
        Farm farm = new Farm();

        Chicken chicken = new Chicken();
        farm.addFarmAnimal(chicken);
        farm.takeCare();
        farm.gainFarmProducts();

        Cow cow = new Cow();
        farm.addFarmAnimal(cow);
        farm.takeCare();
        farm.gainFarmProducts();
    }
}
