package practica_5.pet_manage_system;

public class PetSystem {
    private Pet pet;

    public void addPet(Pet pet) {
        this.pet = pet;
        System.out.println("Лог: Добавили домашнее животное");
    }

    public void feed() {
        this.pet.eat();
        System.out.println("Лог: Покормили животное");
    }

    public void demonstrateBehavior() {
        if (this.pet instanceof Playable) {
            ((Playable) this.pet).play();
        }
        if (this.pet instanceof Walkable) {
            ((Walkable) this.pet).walk();
        }
        System.out.println("Лог: Продемонстрировали поведение животного");
    }
}
