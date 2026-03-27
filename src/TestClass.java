package task2;
@DeprecatedEx(message = "Используйте класс NewClass вместо этого")
public class TestClass {
    public void normalMethod() {
        System.out.println("Это обычный метод");
    }
    @DeprecatedEx(message = "Используйте метод newMethod()")
    public void oldMethod() {
        System.out.println("Это устаревший метод");
    }
    @DeprecatedEx(message = "Этот метод больше не нужен, используйте calculate()")
    public void compute() {
        System.out.println("Старый метод вычислений");
    }
    public void newMethod() {
        System.out.println("Новый метод");
    }
}