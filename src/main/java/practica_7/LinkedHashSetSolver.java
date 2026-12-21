package practica_7;

import java.util.*;

public class LinkedHashSetSolver {
    public static void main(String[] args) {
//        taskFirst();
        taskSecond();
    }

    /*
   Задача 1:
   Создайте LinkedHashSet и добавьте в него 5 строк. Проверьте порядок элементов при выводе.
   */
    public static void taskFirst() {
        Set<String> set = new LinkedHashSet<>();

        set.add("One");
        set.add("Two");
        set.add("Three");
        set.add("Four");
        set.add("Five");

        System.out.println(set);
    }

    /*
    Задача 2:
    Напишите метод, который добавляет элемент в LinkedHashSet, но не добавляет дубликаты.
     */
    public static void taskSecond() {
        Set<Integer> set = new LinkedHashSet<>();

        addUniqueElement(set, 1);
        addUniqueElement(set, 1);
        addUniqueElement(set, 1);
        addUniqueElement(set, 2);
        addUniqueElement(set, 2);

        System.out.println(set);
    }

    public static void addUniqueElement(Set<Integer> set, Integer element) {
        if (!set.contains(element)) {
            set.add(element);
        }
    }
}
