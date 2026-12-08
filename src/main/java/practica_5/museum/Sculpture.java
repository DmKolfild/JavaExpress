package practica_5.museum;

public class Sculpture extends Exhibit implements Restorable {
    @Override
    public void restore() {
        System.out.println("Реставрация скульптуры произведена");
    }
}
