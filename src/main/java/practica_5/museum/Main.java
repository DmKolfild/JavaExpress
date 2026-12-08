package practica_5.museum;

public class Main {
    /*
    Сущности: музей, экспонат (манускрипт, экспонат)

    Свойства, действия, связи:
        экспонат: нет свойств

        Подтипы экспоната (наследование):
            manuscript: нет свойств
                Adjust the temperature

            Sculpture: нет свойств
                restore

        музей: экспонат
            добавить экспонат
            проверить температуру
            провести реставрацию
     */
    public static void main(String[] args) {
        Museum museum = new Museum();

        Manuscript manuscript = new Manuscript();
        museum.addExhibit(manuscript);
        museum.checkHumidity();
        museum.checkRestoration();

        Sculpture sculpture = new Sculpture();
        museum.addExhibit(sculpture);
        museum.checkHumidity();
        museum.checkRestoration();
    }
}
