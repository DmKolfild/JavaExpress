package practica_7;

import java.util.*;

public class LinkedHashMapSolver {
    public static void main(String[] args) {
//        taskFirst();
//        taskSecond();
        taskThird();
    }

    /*
    Задача 1:
    Создайте LinkedHashMap и добавьте в него 5 элементов. Выведите их в порядке добавления.
     */
    public static void taskFirst() {
        Map<String, Integer> map = new LinkedHashMap<>(5);

        map.put("Dima", 18);
        map.put("Ivan", 22);
        map.put("Petr", 43);
        map.put("Sasha", 13);
        map.put("Oleg", 77);

        System.out.println(map);
    }

    /*
    Задача 2:
    Реализуйте телефонную книгу с LinkedHashMap. Добавьте и найдите контакт.
    */
    public static void taskSecond() {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> map = new LinkedHashMap<>();

        map.put("Dima", "+79991232234");
        map.put("Ivan", "+79991232235");
        map.put("Petr", "+79991232299");
        map.put("Sasha", "+79051232234");
        map.put("Oleg", "+79011232234");

        System.out.print("Enter name: ");
        var name = scanner.next();

        if (map.containsKey(name)) {
            System.out.println("Phone number: " + map.get(name));
        } else {
            System.out.println("Phone number not found");
        }
    }

    /*
    Задача 3:
    Создайте LinkedHashMap, который хранит историю просмотров пользователя (максимум 10 элементов).
    */
    public static void taskThird() {
        SequencedMap<Integer, String> map = new LinkedHashMap<>();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter pageId: ");
        var id = scanner.nextInt();

        while (id >= 0) {
            System.out.print("Enter pageName: ");
            var pageName = scanner.next();

            if (map.size() == 10 && !map.containsKey(id)) {
                map.pollFirstEntry();
            }
            // Добавляем новую запись. При совпадении ИД обновляем существующую
            map.put(id, pageName);

            System.out.print("Enter pageId: ");
            id = scanner.nextInt();
        }

        System.out.println(map);
    }
}
