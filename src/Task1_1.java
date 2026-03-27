package task1;

public class Task1_1 {
    public static void main(String[] args) {
        Printable printable = () -> System.out.println("Привет, мир!");
        printable.print();
    }
}