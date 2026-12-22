package practica_5.museum;

public class Museum {
    private Exhibit exhibit;

    public void addExhibit(Exhibit exhibit) {
        this.exhibit = exhibit;
        System.out.println("Лог: экспонат добавлен в музей");
    }

    public void checkHumidity() {
        if (exhibit instanceof HumidityCheckable) {
            ((HumidityCheckable) this.exhibit).humidityCheck();
            System.out.println("Лог: проверка влажности произведена");
        } else {
            System.out.println("Лог: проверка влажности не требуется");
        }
    }

    public void checkRestoration() {
        if (exhibit instanceof Restorable) {
            ((Restorable) this.exhibit).restore();
            System.out.println("Лог: реставрация произведена произведена");
        } else {
            System.out.println("Лог: реставрация не требуется");
        }
    }
}
