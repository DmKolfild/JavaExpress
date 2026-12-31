package practica_7;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NavigableMap;
import java.util.TreeMap;

public class ArrayDequeSolver {
    public static void main(String[] args) {
//        taskFirst();
//        taskSecond();
        taskThird();
    }

    /*
    Задача 1:
    Создайте ArrayDeque, добавьте 5 элементов и выведите их.
     */
    public static void taskFirst() {
        Deque<Integer> deque = new ArrayDeque<>();

        deque.offer(2);
        deque.offer(1);
        deque.offer(5);
        deque.offer(3);
        deque.offer(4);

        System.out.println(deque);
    }

    /*
    Задача 2:
    Используйте ArrayDeque как стек: добавьте элементы и извлеките их в обратном порядке.
    */
    public static void taskSecond() {
        Deque<Integer> deque = new ArrayDeque<>();

        deque.offerLast(2);
        deque.offerLast(1);
        deque.offerLast(5);
        deque.offerLast(3);
        deque.offerLast(4);

        while (!deque.isEmpty()) {
            System.out.println(deque.pollLast());
        }
    }

    /*
    Задача 3:
    Используйте ArrayDeque как очередь: добавьте элементы в начало и конец, извлеките из обоих концов.
    */
    public static void taskThird() {
        Deque<Integer> deque = new ArrayDeque<>();

        deque.offerLast(2);
        deque.offerLast(1);
        deque.offerLast(5);

        deque.offerFirst(3);
        deque.offerFirst(4);
        deque.offerFirst(6);

        System.out.println("First element is precessed: " + deque.pollFirst());
        System.out.println("First element is precessed: " + deque.pollFirst());
        System.out.println("Last element is precessed: " + deque.pollLast());
        System.out.println("Last element is precessed: " + deque.pollLast());
    }
}
