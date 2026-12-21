package practica_7;

import java.util.NavigableSet;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.TreeSet;

public class PriorityQueueSolver {
    public static void main(String[] args) {
        taskFirst();
    }

    /*
    Задача 1:
    Создайте PriorityQueue и добавьте 5 чисел. Выведите их в порядке удаления.
     */
    public static void taskFirst() {
        Queue<Integer> queue = new PriorityQueue<>();

        queue.offer(2);
        queue.offer(1);
        queue.offer(3);
        queue.offer(5);
        queue.offer(4);

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
