package practica_5.botanical_garden;

public class Main {
    /*
    Сущности: ботанический сад, растение (орхидея, кактус)

    Свойства, действия, связи:
        растение: нет свойств
            обеспечить влагу
            обеспечить свет

        подтипы растения (наследование):
            орхидея: нет свойств
                обеспечить влагу (обильно опрыскать и полить)
                обеспечить свет (переместить в тень)
            кактус: нет свойств
                обеспечить влагу (полить двумя капелями воды)
                обеспечить свет (переместить на свет)

         ботанический сад: растение
            добавить растение
            обеспечить уход
     */
    public static void main(String[] args) {
        BotanicalGarden botanicalGarden = new BotanicalGarden();

        Cactus cactus = new Cactus();
        botanicalGarden.addPlant(cactus);
        botanicalGarden.takeCare();

        Orchid orchid = new Orchid();
        botanicalGarden.addPlant(orchid);
        botanicalGarden.takeCare();
    }
}
