package practica_5.aquarium;

public class Main {
    /*
    Сущности: аквариум, морское существо (Акула, Морская звезда)

    Свойства, действия, связь:
        Морское существо - нет свойств

        Подтипы Морского существа (наследование):
            Акула - нет свойств
                Плавает

            Морская звезда - нет свойств
                Ползает

        Аквариум - морское существо
            добавить морское существо
            продемонстрировать поведение
     */
    public static void main (String[] args) {
        Aquarium aquarium = new Aquarium();

        Starfish starfish = new Starfish();
        aquarium.addSeaCreature(starfish);
        aquarium.demonstrateBehaviour();

        Shark shark = new Shark();
        aquarium.addSeaCreature(shark);
        aquarium.demonstrateBehaviour();
    }
}
