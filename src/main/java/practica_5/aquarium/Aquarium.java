package practica_5.aquarium;

public class Aquarium {
    private SeaCreature seaCreature;

    public void addSeaCreature(SeaCreature seaCreature) {
        this.seaCreature = seaCreature;
        System.out.println("Лог: Добавили морское существо");
    }

    public void demonstrateBehaviour() {
        if (this.seaCreature instanceof Crawlable) {
            ((Crawlable) this.seaCreature).crawl();
        }
        if (this.seaCreature instanceof Swimmable) {
            ((Swimmable) this.seaCreature).swim();
        }
        System.out.println("Лог: Продемонстрировали поведение морского существа");
    }
}
