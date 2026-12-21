package practica_7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListSolver {
    public static void main(String[] args) {
//        taskFirst();
//        taskSecond(new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)));
//        taskThird(new ArrayList<>(Arrays.asList("first", "second", "third")));
//        taskFourth(new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5)));
        taskFifth(Arrays.asList(-3, 4, -23, 10, -5, 7));
    }

    /*
    Задача 1:
    Создайте ArrayList из 5 чисел. Добавьте ещё одно число в конец. Выведите весь список.
     */
    public static void taskFirst() {
        List<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        list.add(6);

        System.out.println(list);
    }

    /*
    Задача 2:
    Напишите программу, которая выводит все чётные числа из ArrayList.
    */
    public static void taskSecond(List<Integer> list) {
        list.forEach(element -> {
            if (element % 2 == 0) {
                System.out.println(element);
            }
        });
    }

    /*
    Задача 3:
    Создайте ArrayList из строк. Найдите в нём самую длинную строку и выведите её.
    */
    public static void taskThird(List<String> list) {
        String maxString = "";

        for (String element : list) {
            if (maxString.length() < element.length()) {
                maxString = element;
            }
        }
        System.out.println("The string with max length: " + maxString);
    }

    /*
    Задача 4:
    Создайте ArrayList из целых чисел. Напишите программу, которая вычисляет и выводит сумму всех чисел в списке.
    */
    public static void taskFourth(List<Integer> list) {
        int sum = 0;

        for (Integer element : list) {
            sum += element;
        }
        System.out.println("Sum: " + sum);
    }

    /*
    Задача 5:
    Создайте ArrayList из целых чисел. Напишите программу, которая находит и выводит максимальное число из списка.
     */
    public static void taskFifth(List<Integer> list) {
        int max;

        if (list.isEmpty()) {
            System.out.println("List is Empty!");
            return;
        }
        max = list.getFirst();

        for (int i = 1; i < list.size(); i++) {
            int listElement = list.get(i);

            if (listElement > max) {
                max = listElement;
            }
        }

        System.out.println("Max: " + max);
    }
}
