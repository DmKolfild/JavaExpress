package practica_7;

import java.util.*;

public class HashMapSolver {
    public static void main(String[] args) {
//        taskFirst();
//        taskSecond();
        taskThird();
    }

    /*
    Задача 1:
    Создайте HashMap<String, Integer>, добавьте 5 пар (имя – возраст) и выведите все записи.
     */
    public static void taskFirst() {
        Map<String, Integer> map = new HashMap<>(5);

        map.put("Dima", 18);
        map.put("Ivan", 22);
        map.put("Petr", 43);
        map.put("Sasha", 13);
        map.put("Oleg", 77);

        System.out.println(map);
    }

    /*
    Задача 2:
    Проверьте, есть ли определённое имя в HashMap.
    */
    public static void taskSecond() {
        Scanner scanner = new Scanner(System.in);
        Map<String, Integer> map = new HashMap<>();

        map.put("Dima", 18);
        map.put("Ivan", 22);
        map.put("Petr", 43);
        map.put("Sasha", 13);
        map.put("Oleg", 77);

        System.out.print("Enter name: ");
        var name = scanner.next();

        System.out.println(name + " is there: " + map.containsKey(name));
    }

    /*
    Задача 3:
    Реализуйте метод, который печатает из HashMap всех пользователей младше 18 лет.
    */
    public static void taskThird() {
        Map<String, Integer> map = new HashMap<>();

        map.put("Dima", 17);
        map.put("Ivan", 22);
        map.put("Petr", 43);
        map.put("Sasha", 13);
        map.put("Oleg", 77);

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() < 18) {
                System.out.println(entry);
            }
        }
    }
}
