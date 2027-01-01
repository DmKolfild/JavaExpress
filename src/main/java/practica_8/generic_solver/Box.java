package practica_8.generic_solver;

/*
1. Задача на дженерик класс
Условие задачи: Разработайте дженерик класс Box, который может хранить объекты любого типа.
Класс должен иметь методы для установки и получения значения объекта, хранящегося внутри.
 */
public class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}

class TestBox {
    public static void main(String[] args) {
        Box<Integer> box1 = new Box<>(123);
        System.out.println(box1.getValue());
        box1.setValue(43);
        System.out.println(box1.getValue());

        Box<String> box2 = new Box<>("TEST 1");
        System.out.println(box2.getValue());
        box2.setValue("TEST 2");
        System.out.println(box2.getValue());
    }
}