package practica_5.aquarium;

public class Starfish extends SeaCreature implements Crawlable {
    @Override
    public void crawl() {
        System.out.println("Морская звезда медленно ползет");
    }
}
