package practica_7;

import java.util.*;

public class TreeMapSolver {
    public static void main(String[] args) {
//        taskFirst();
//        taskSecond();
        taskThird();
    }

    /*
    Задача 1:
    Создайте TreeMap и добавьте 5 ключей (имена) и значений (баллы). Выведите отсортированные данные.
     */
    public static void taskFirst() {
        NavigableMap<String, Integer> map = new TreeMap<>();

        map.put("Ivan5", 5);
        map.put("Ivan2", 4);
        map.put("Ivan4", 7);
        map.put("Ivan3", 2);
        map.put("Ivan1", 1);

        System.out.println(map);
    }

    /*
    Задача 2:
    Найдите минимальный и максимальный ключ в TreeMap.
    */
    public static void taskSecond() {
        NavigableMap<String, Integer> map = new TreeMap<>();

        map.put("Ivan5", 5);
        map.put("Ivan2", 4);
        map.put("Ivan4", 7);
        map.put("Ivan3", 2);
        map.put("Ivan1", 1);

        System.out.println("Min key: " + map.firstKey());
        System.out.println("Max key: " + map.lastKey());
    }

    /*
    Задача 3:
    Реализуйте TreeMap, который хранит сотрудников и их ID, с возможностью поиска ближайшего большего ID.
    */
    public static void taskThird() {
        NavigableMap<Integer, String> map = new TreeMap<>();

        map.put(5, "Ivan5");
        map.put(2, "Ivan2");
        map.put(1, "Ivan4");
        map.put(3, "Ivan3");
        map.put(4, "Ivan1");

        var number = 3;
        System.out.println("Higher number: " + map.higherKey(number));
    }
}
