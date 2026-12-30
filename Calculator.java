public class Calculator {

    // TODO: проверить деление на ноль
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Деление на ноль невозможно");
        }
        return (double) a / b;
    }
System.out.println("12");
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Сумма: " + calc.add(10, 5));
        System.out.println("Разность: " + calc.subtract(10, 5));
    }
}