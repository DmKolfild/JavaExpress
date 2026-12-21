package practica_7;

import java.util.*;

public class TasksSolver {
    public static void main(String[] args) {
//        uniqueIdUsers();
//        queueTask();
//        keyValueKeeper();
//        countVisits();
//
//        System.out.println("The sequence of parentheses is solvable: " + sequenceParenthesesResolve("[][][][[[]]]"));
//        System.out.println("The sequence of parentheses is solvable: " + sequenceParenthesesResolve("[[[]]]"));
//        System.out.println("The sequence of parentheses is solvable: " + sequenceParenthesesResolve("[]["));
//        System.out.println("The sequence of parentheses is solvable: " + sequenceParenthesesResolve("]["));
//        System.out.println("The sequence of parentheses is solvable: " + sequenceParenthesesResolve("]"));
//
//        uniqueWords("LKJ shf we o");
//        uniqueWords("LKJ LKJ shf we shf");
//        uniqueWords("a a a a");
    }

    /*
    1. Хранение уникальных идентификаторов пользователей
    Задача:
    Проверить, есть ли пользователь с заданным ID.
     */
    public static void uniqueIdUsers() {
        Set<Integer> set = new HashSet<>();

        set.add(2);
        set.add(3);
        set.add(1);
        set.add(10);

        if (set.contains(3)) {
            System.out.println("User is there!");
        } else {
            System.out.println("User is not found");
        }
    }

    /*
    2. Очередь задач для обработки
    Задача:
    Хранить задачи в порядке поступления и обрабатывать по очереди.
     */
    public static void queueTask() {
        Queue<String> queue = new ArrayDeque<>();

        queue.offer("Task 1");
        queue.offer("Task 2");
        queue.offer("Task 3");

        for (String element : queue) {
            System.out.println("Task is processed: " + queue.poll());
        }
    }

    /*
    3. Хранение ключей и значений (настройки приложения)
    Задача:
    Хранить параметры приложения по имени и значению.
     */
    public static void keyValueKeeper() {
        Map<String, String> map = new HashMap<>();

        map.put("Key 1", "Value 1");
        map.put("Key 2", "Value 2");
        map.put("Key 3", "Value 3");

        System.out.println(map);
    }

    /*
    4. Учёт посещений страниц
    Задача:
    Отслеживать уникальные страницы и общее количество посещений.
     */
    public static void countVisits() {
        Map<String, Integer> map = new HashMap<>();

        map.put("Page 1", 0);
        map.put("Page 2", 0);
        map.put("Page 3", 0);

        Scanner scanner = new Scanner(System.in);
        // фиксируем количество посещений
        System.out.print("Enter Page name: ");
        var name = scanner.nextLine();
        while (!name.isEmpty()) {
            if (map.containsKey(name)) {
                map.put("Page 1", map.get(name) + 1);
            }

            System.out.print("Enter Page name: ");
            name = scanner.nextLine();
        }

        System.out.println("Unique visits: " + map);
    }

    /*
    7. Проверка корректности скобочной последовательности
    Задача:
    Определить, правильно ли расставлены скобки.
     */
    public static Boolean sequenceParenthesesResolve(String str) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c: str.toCharArray()) {
            if (c == '[') {
                stack.offerLast(c);
            } else if (c == ']' && !stack.isEmpty()) {
                stack.pollLast();
            } else {
                return false;
            }
        }

        return stack.isEmpty();
    }

    /*
    8. Уникальные слова в тексте
    Задача:
    Получить все уникальные слова и их количество.
     */
    public static void uniqueWords(String str) {
        var words = str.split(" ");

        var uniqueWords = new HashSet<>(Arrays.asList(words));

        System.out.println("Unique words: " + uniqueWords);
        System.out.println("Count of unique words: " + uniqueWords.size());
    }
}
