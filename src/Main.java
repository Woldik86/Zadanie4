import task1.*;
import task2.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== Задание 1.1 ==========");
        task1.Task1_1.main(args);
        System.out.println("\n========== Задание 1.2 ==========");
        task1.Task1_2.main(args);
        System.out.println("\n========== Задание 1.3 ==========");
        task1.Task1_3.main(args);
        System.out.println("\n========== Задание 2.1 ==========");
        DeprecatedHandler handler = new DeprecatedHandler();
        handler.processClass(TestClass.class);
        TestClass testObject = new TestClass();
        System.out.println("Вызов методов:");
        testObject.normalMethod();
        testObject.oldMethod();
        testObject.newMethod();
        testObject.compute();
    }
}