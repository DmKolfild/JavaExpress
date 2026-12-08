package practica_5.museum;

public class Manuscript extends Exhibit implements HumidityCheckable {

    @Override
    public void humidityCheck() {
        System.out.println("Проверка влажности для манускрипта произведена");
    }
}
