package practica_5.entertainment_park;

public class RollerCoaster extends Attraction implements SecurityCheckable {
    @Override
    public void securityCheck() {
        System.out.println("Проверка безопасности американский горок проведена");
    }
}
