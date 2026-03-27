package task1;

import java.util.function.Predicate;

public class Task1_2 {
    public static void main(String[] args) {
        Predicate<String> isNotNull = str -> str != null;
        Predicate<String> isNotEmpty = str -> !str.isEmpty();
        Predicate<String> isValid = isNotNull.and(isNotEmpty);
        String test1 = "Hello";
        String test2 = "";
        String test3 = null;
        String test4 = "   ";

        System.out.println("Проверка строки '" + test1 + "': " + isValid.test(test1));
        System.out.println("Проверка строки '' (пустая): " + isValid.test(test2));
        System.out.println("Проверка строки null: " + isValid.test(test3));
        System.out.println("Проверка строки '   ' (пробелы): " + isValid.test(test4));
    }
}