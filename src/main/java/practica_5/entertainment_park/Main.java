package practica_5.entertainment_park;

import practica_5.farm.Cow;

public class Main {
    /*
    Сущности: парк развлечений, аттракцион (американские горки, карусель)

    Свойства, действия, связи:
        аттракцион: нет свойств

        подтипы аттракциона (наследование):
            американские горки: нет свойств
                проверить безопасность

            карусель: нет свойств
                произвести техническое обслуживание

         парк развлечений: аттракцион
            добавить аттракцион
            проверить аттракцион
     */
    public static void main(String[] args) {
        EntertainmentPark entertainmentPark = new EntertainmentPark();

        RollerCoaster rollerCoaster = new RollerCoaster();
        entertainmentPark.addAttraction(rollerCoaster);
        entertainmentPark.checkAttraction();

        Carousel carousel = new Carousel();
        entertainmentPark.addAttraction(carousel);
        entertainmentPark.checkAttraction();
    }
}
