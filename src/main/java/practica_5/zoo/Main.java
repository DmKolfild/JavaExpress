package practica_5.zoo;

public class Main {
    /*
    Сущности: зоопарк, животное (птица, слон)

    Действия, свойства, связи:
        животное - свойств нет
            издать звук
            передвинуться

        Потипы Животного (наследование):
            Подвиды: (наследники)
                Птица - свойств нет
                    издать звук (чирикать)
                    передвинуться (лететь)
                Слон
                    издать звук (трубить)
                    передвинуться (ходить)

        Зоопарк - животное
            добавить животное
            демонстрировать поведение

     */
    public static void main(String[] args) {
        Bird bird = new Bird();

        Zoo zoo = new Zoo();
        zoo.addNewAnimal(bird);
        zoo.demonstrateBehaviour();

        Elephant elephant = new Elephant();
        zoo.addNewAnimal(elephant);
        zoo.demonstrateBehaviour();
    }
}
