package practica_8.exception_solver;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.regex.Pattern;

public class ExceptionSolver {
    public static void main(String[] args) {
//        firstTask("data.txt");
//        firstTask("src/main/java/practica_8/data1.txt");
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Введите первое число: ");
//        var firstNumber = scanner.nextDouble();
//        System.out.print("Введите первое число: ");
//        var secondNumber = scanner.nextDouble();
//        secondTask(firstNumber, secondNumber);
//
//        try {
//            thirdTask(18);
//        } catch (NotValidAgeException e) {
//            System.out.println(e.getMessage());
//        }
//        try {
//            thirdTask(-34);
//        } catch (NotValidAgeException e) {
//            System.out.println(e.getMessage());
//        }        try {
//            thirdTask(160);
//        } catch (NotValidAgeException e) {
//            System.out.println(e.getMessage());
//        }
//
//        fourthTask("test@google.com");
//        fourthTask("test@googlecom"); // выброс исключения NotValidEmail
//        fourthTask("testgoogle.com");  // выброс исключения NotValidEmail
    }

    /*
    1. Обработка проверяемого исключения
    Условие задачи:
    Напишите программу, которая пытается открыть файл с именем "data.txt".
    Если файл не найден, программа должна обработать исключение и вывести сообщение: "Файл не найден".
    */
    public static void firstTask(String fileName) {
        try {
            new BufferedReader(new FileReader(fileName));
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        } finally {
            System.out.println("Завершена попытка чтения файла: " + fileName);
        }
    }

    /*
    2. Обработка непроверяемого исключения
    Условие задачи: Напишите метод, который принимает на вход два числа и выполняет их деление.
    Обработайте ситуацию, когда второе число равно нулю, чтобы избежать исключения при делении.
    */
    public static void secondTask(double firstNumber, double secondNumber) {
        try {
            if (secondNumber == 0.0d) {
                throw new ArithmeticException("На ноль делить нельзя");
            }
            var result = firstNumber / secondNumber;
            System.out.printf("Результат деления: " + result);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }

    /*
    3. Создание и использование собственного проверяемого исключения
    Условие задачи: Разработайте метод, который проверяет валидность возраста пользователя.
    Если возраст меньше 0 или больше 150, метод должен выбрасывать проверяемое исключение.
    */
    public static void thirdTask(int age) throws NotValidAgeException {
        if (age < 0) {
            throw new NotValidAgeException("Возраст меньше 0");
        } else if (age > 150) {
            throw new NotValidAgeException("Возраст больше 150");
        }
        System.out.println("Возврат валиден");
    }

    /*
    4. Создание и использование собственного непроверяемого исключения
    Условие задачи: Напишите функцию, которая принимает строку в качестве аргумента и проверяет,
     является ли строка правильным электронным адресом. Если строка не удовлетворяет критериям,
     функция должна выбрасывать непроверяемое исключение.
     */
    public static void fourthTask(String email) {
        if (!Pattern.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", email)) {
            throw new NotValidEmail("Не валидный email: " + email);
        }
        System.out.println("Email валиден");
    }
}
