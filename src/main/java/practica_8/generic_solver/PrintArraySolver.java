package practica_8.generic_solver;

/*
2. Задача на дженерик метод
Условие задачи: Напишите дженерик метод printArray,
который принимает массив элементов любого типа и выводит каждый элемент массива на консоль.
 */
public class PrintArraySolver {
    public static void main(String[] args) {
        printArray(new Integer[]{1, 2, 4});
        printArray(new String[]{"Test 1", "Test 2", "Test 3"});
    }

    public static <T> void printArray(T[] array) {
        for (T t : array) {
            System.out.println(t);
        }
    }
}
