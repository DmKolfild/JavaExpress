package practica_5.pet_manage_system;

public class Main {
    /*
    Сущности: система по управлению животными, домашний питомец (собака, кошка)

    Действия, свойства, связи:
        домашний питомец - свойств нет
            кушать

        подтипы домашнего питомца (наследование):
            кошка (домашний питомец) - свойств нет
                играет
                кушать (ест влажный корм)

            собака (домашний питомец) - свойств нет
                гулять
                кушать (ест сухой корм)

        Система по управлению животными - домашний питомец
            Добавить питомца
            накормить
            продемонстрировать поведение
     */

    public static void main() {
        PetSystem petSystem = new PetSystem();

        Dog dog = new Dog();
        petSystem.addPet(dog);
        petSystem.feed();
        petSystem.demonstrateBehavior();

        Cat cat = new Cat();
        petSystem.addPet(cat);
        petSystem.feed();
        petSystem.demonstrateBehavior();
    }
}
