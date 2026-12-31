package practica_7;

import java.util.*;

public class HashSetSolver {
    public static void main(String[] args) {
//        taskFirst();
//        taskSecond();
//        System.out.println(taskThird(Arrays.asList("1", "2", "3", "1", "2", "3")));
        taskFourth();
    }

    /*
    Задача 1:
    Создайте HashSet из 5 чисел и выведите его содержимое.
     */
    public static void taskFirst() {
        Set<Integer> set = new HashSet<>();

        set.add(0);
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);

        System.out.println(set);
    }

    /*
    Задача 2:
    Добавьте в HashSet 10 чисел. Проверьте, содержит ли он заданное число.
    */
    public static void taskSecond() {
        Set<Integer> set = new HashSet<>();

        set.add(0);
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);
        set.add(6);
        set.add(7);
        set.add(8);
        set.add(9);

        System.out.println("Contains 6: " + set.contains(6));
        System.out.println("Contains 12: " + set.contains(12));
    }

    /*
    Задача 3:
    Реализуйте метод, который принимает List<String> и возвращает Set<String> без дубликатов.
    */
    public static Set<String> taskThird(List<String> list) {
        return new HashSet<>(list);
    }

    /*
    Задача 4:
    Создайте HashSet, содержащий набор имен. Напишите программу, которая проверяет, содержится ли ваше имя в множестве, и выводит соответствующее сообщение.
    */
    public static void taskFourth() {
        Set<String> set = new HashSet<>();
        Scanner scanner = new Scanner(System.in);

        set.add("Dima");
        set.add("Sasha");
        set.add("Ivan");

        System.out.print("Enter name: ");
        var name = scanner.next();

        System.out.println(name + " is there: " + set.contains(name));
    }
}
