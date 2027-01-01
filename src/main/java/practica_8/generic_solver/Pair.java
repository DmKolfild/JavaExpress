package practica_8.generic_solver;

/*
3. Задача на дженерик с двумя типами данных
Условие задачи: Создайте класс Pair, который может хранить два объекта разных типов.
Класс должен позволять получать и устанавливать каждый из этих объектов.
 */
public class Pair<T1, T2> {
    private T1 firstValue;
    private T2 secondValue;

    public Pair(T1 firstValue, T2 secondValue) {
        this.firstValue = firstValue;
        this.secondValue = secondValue;
    }

    public T1 getFirstValue() {
        return firstValue;
    }

    public void setFirstValue(T1 firstValue) {
        this.firstValue = firstValue;
    }

    public T2 getSecondValue() {
        return secondValue;
    }

    public void setSecondValue(T2 secondValue) {
        this.secondValue = secondValue;
    }
}

class TestPair {
    public static void main(String[] args) {
        Pair<Integer, String> pair1 = new Pair<>(123, "Test 1");
        System.out.println(pair1.getFirstValue());
        System.out.println(pair1.getSecondValue());
        pair1.setFirstValue(345);
        pair1.setSecondValue("new value");
        System.out.println(pair1.getFirstValue());
        System.out.println(pair1.getSecondValue());

        Pair<Double, Long> pair2 = new Pair<>(123.0, 12L);
        System.out.println(pair2.getFirstValue());
        System.out.println(pair2.getSecondValue());
        pair2.setFirstValue(-0.2334);
        pair2.setSecondValue(34223423L);
        System.out.println(pair2.getFirstValue());
        System.out.println(pair2.getSecondValue());
    }
}