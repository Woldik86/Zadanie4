package task1;

import java.util.function.Predicate;

public class Task1_3 {
    public static void main(String[] args) {
        Predicate<String> checkString = str -> {
            if (str == null || str.isEmpty()) {
                return false;
            }
            char firstChar = str.charAt(0);
            char lastChar = str.charAt(str.length() - 1);
            return (firstChar == 'J' || firstChar == 'N') && lastChar == 'A';
        };
        String[] testStrings = {
                "JavaA",
                "NataA",
                "KotlinA",
                "JavaB",
                "N",
                null,
                "Nata"
        };
        for (String str : testStrings) {
            System.out.println("Строка: " + str + " -> " + checkString.test(str));
        }
    }
}