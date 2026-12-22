package practica_5.zoo;

public class Zoo {
    private Animal animal;

    public void addNewAnimal(Animal animal) {
        this.animal = animal;
        System.out.println("Лог: Добавили животное");
    }

    public void demonstrateBehaviour() {
        this.animal.makeSound();
        this.animal.move();
        System.out.println("Лог: Продемонстрировали поведение животного");
    }
}
