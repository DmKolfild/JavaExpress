package practica_7;

import java.util.*;

public class LinkedListSolver {
    public static void main(String[] args) {
//        taskFirst(new LinkedList<>(Arrays.asList("one", "two", "three", "four", "five")));
//        taskSecond();
//        taskThird(new LinkedList<>(Arrays.asList("one", "two", "three", "four", "five")));
//        taskFourth(new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5)));
        taskFifth(Arrays.asList(-3, 4, -23, 10, -5, 7));
    }

    /*
    Задача 1:
    Создайте LinkedList и добавьте в него 5 строк. Выведите все элементы списка.
    */
    public static void taskFirst(List<String> list) {
        list.forEach(System.out::println);
    }

    /*
    Задача 2:
    Реализуйте очередь задач с LinkedList. Добавьте 3 задачи и обработайте их в порядке поступления.
     */
    public static void taskSecond() {
        Deque<String> list = new LinkedList<>();

        list.offerLast("First task");
        list.offerLast("Second task");
        list.offerLast("Third task");

        while (!list.isEmpty()) {
            System.out.println("Task processed: " + list.pollFirst());
        }
    }

    /*
    Задача 3:
    Создайте LinkedList, содержащий несколько строк. Напишите программу, которая печатает первый и последний элементы списка.
     */
    public static void taskThird(List<String> list) {
        System.out.println("First Element: " + list.getFirst());
        System.out.println("Last Element: " + list.getLast());
    }

    /*
    Задача 4:
    Создайте LinkedList из целых чисел. Напишите программу, которая вычисляет сумму элементов списка.
     */
    public static void taskFourth(List<Integer> list) {
        int sum = 0;

        for (Integer integer : list) {
            sum += integer;
        }

        System.out.println("Sum: " + sum);
    }

    /*
    Задача 5:
    Используйте ListIterator для прохода по LinkedList в обоих направлениях.
     */
    public static void taskFifth(List<Integer> list) {
        ListIterator<Integer> iterator = list.listIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
        while (iterator.hasPrevious()) {
            System.out.println(iterator.previous());
        }
    }
}
