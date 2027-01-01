package practica_8.additional_solver;

import java.util.*;

public class Main {
    public static void main(String[] args) {
//         Обобщённый класс
        System.out.println("\n\nОбобщённый класс");
        Storage<String> storage1 = new Storage<>();
        Storage<Integer> storage2 = new Storage<>();

        storage1.setItem("String storage");
        storage2.setItem(123);
        System.out.println(storage1.getItem());
        System.out.println(storage2.getItem());

        storage1.setItem("String storage (new value)");
        storage2.setItem(-145);
        System.out.println(storage1.getItem());
        System.out.println(storage2.getItem());

//        Обобщённый метод
        System.out.println("\n\nОбобщённый метод");
        printList(Arrays.asList(1, 2, 3));
        printList(Arrays.asList("Test 1", "Test 2", "Test 3"));

//        Работа с числами
        System.out.println("\n\nРабота с числами");
        NumberBox<Integer> numberBox1 = new NumberBox<>(Arrays.asList(1, 2, 3, 4));
        System.out.println("Сумма чисел: " + numberBox1.getSum());
        NumberBox<Float> numberBox2 = new NumberBox<>(Arrays.asList(10f, 20f, 3f, 40f));
        System.out.println("Сумма чисел: " + numberBox2.getSum());
//        NumberBox<String> stringBox = new NumberBox<>(Arrays.asList("12", "33")); // ошибка компиляции

//        Ограничение сверху
        System.out.println("\n\nОграничение сверху");
        sum(Arrays.asList(1, 2, 3, 4));
        sum(Arrays.asList(10f, 20f, 3f, 40f));
//        sum(Arrays.asList("12", "33"));  // ошибка компиляции

//        Ограничение снизу
        System.out.println("\n\nОграничение снизу");
        List<Number> list = new ArrayList<>();
        addNumbers(list);
        addNumbers(list);
        System.out.println(list);

//        Обобщённый интерфейс
        System.out.println("\n\nОбобщённый интерфейс");
        Container<Integer> person = new Person();
        person.add(12);
        person.add(4);
        System.out.println(person.get());
        person.add(333);
        person.add(1);
        person.add(-45);
        System.out.println(person.get());

//        Коллекция с обобщёнными типами
        System.out.println("\n\nКоллекция с обобщёнными типами");
        Map<Integer, String> map1 = new HashMap<>();
        map1.put(1, "one");
        map1.put(2, "two");
        printKeyValue(map1);

        Map<String, Double> map2 = new HashMap<>();
        map2.put("one", 32.5);
        map2.put("two", 0.0);
        map2.put("three", -1.3);
        printKeyValue(map2);
    }

    public static <T> void printList(List<T> list) {
        list.forEach(System.out::println);
    }

    public static <T extends Number> void sum(List<T> list) {
        double sum = 0;

        for (T t : list) {
            sum += t.doubleValue();
        }

        System.out.println("Сумма элементов списка: " + sum);
    }

    public static void addNumbers(List<? super Number> list) {
        list.add(12);
        list.add(3);
    }

    public static <K, V> void printKeyValue(Map<K, V> map) {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " Value: " + entry.getValue());
        }
    }
}
