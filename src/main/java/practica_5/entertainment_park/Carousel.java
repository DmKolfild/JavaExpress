package practica_5.entertainment_park;

public class Carousel extends Attraction implements MaintenancePerformable {
    @Override
    public void maintenancePerform() {
        System.out.println("Техническое обслуживание карусели проведено");
    }
}
