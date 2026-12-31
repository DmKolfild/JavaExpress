package practica_7;

import java.util.*;

public class TreeSetSolver {
    public static void main(String[] args) {
        taskFirst();
//        taskSecond();
//        taskThird();
    }

    /*
    Задача 1:
    Создайте TreeSet из 5 чисел и выведите его. Обратите внимание на порядок.
     */
    public static void taskFirst() {
        NavigableSet<Integer> set = new TreeSet<>();

        set.add(2);
        set.add(1);
        set.add(3);
        set.add(5);
        set.add(4);

        System.out.println(set);
    }

    /*
    Задача 2:
    Напишите метод, который добавляет числа в TreeSet, но не позволяет добавить дубликаты.
    */
    public static void taskSecond() {
        NavigableSet<Integer> set = new TreeSet<>();

        addUniqueElement(set, 3);
        addUniqueElement(set, 2);
        addUniqueElement(set, 2);
        addUniqueElement(set, 5);
        addUniqueElement(set, 3);
        addUniqueElement(set, 3);

        System.out.println(set);
    }

    public static void addUniqueElement(Set<Integer> set, Integer element) {
        if (!set.contains(element)) {
            set.add(element);
        }
    }

    /*
    Задача 3:
    Найдите ближайшее большее и меньшее число к заданному в TreeSet.
    */
    public static void taskThird() {
        NavigableSet<Integer> set = new TreeSet<>();

        set.add(2);
        set.add(1);
        set.add(3);
        set.add(5);
        set.add(4);

        var number = 3;
        System.out.println("Lower number: " + set.lower(number));
        System.out.println("Higher number: " + set.higher(number));
    }
}
