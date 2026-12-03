package calculator;

public class Calculator {
    public static double add(double a, double b) {
        validate(a, b);
        return a + b;
    }

    public static double subtract(double a, double b) {
        validate(a, b);
        return a - b;
    }

    public static double multiply(double a, double b) {
        validate(a, b);
        return a * b;
    }

    public static double divide(double a, double b) {
        validate(a, b);
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль");
        }
        return a / b;
    }

    public static double sqrt(double a) {
        validate(a, 0);
        if (a < 0) {
            throw new InvalidInputException("Корінь з від'ємного числа: " + a);
        }
        return Math.sqrt(a);
    }

    private static void validate(double a, double b) {
        if (!Double.isFinite(a) || !Double.isFinite(b)) {
            throw new InvalidInputException("Некоректні вхідні значення: " + a + ", " + b);
        }
    }
}
