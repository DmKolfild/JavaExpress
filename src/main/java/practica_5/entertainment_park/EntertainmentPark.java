package practica_5.entertainment_park;

public class EntertainmentPark {
    private Attraction attraction;

    public void addAttraction(Attraction attraction) {
        this.attraction = attraction;
        System.out.println("Лог: аттракцион добавлен");
    }

    public void checkAttraction() {
        if (this.attraction instanceof MaintenancePerformable) {
            ((MaintenancePerformable) this.attraction).maintenancePerform();
        }
        if (this.attraction instanceof SecurityCheckable) {
            ((SecurityCheckable) this.attraction).securityCheck();
        }
        System.out.println("Лог: Проверка аттракциона произведена");
    }
}
