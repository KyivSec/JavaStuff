package calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Введіть перше число:");
            String first = scanner.nextLine();
            System.out.println("Введіть друге число:");
            String second = scanner.nextLine();
            System.out.println("Введіть операцію (+, -, *, /, sqrt):");
            String operation = scanner.nextLine();
            System.out.println("Результат: " + calculate(first, second, operation));
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введено не число");
        } catch (ArithmeticException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (InvalidInputException e) {
            System.out.println("Помилка вводу: " + e.getMessage());
        } finally {
            System.out.println("Обробку запиту завершено");
        }
    }

    public static double calculate(String first, String second, String operation) {
        double a = Double.parseDouble(first.trim());
        double b = Double.parseDouble(second.trim());
        return switch (operation.trim()) {
            case "+" -> Calculator.add(a, b);
            case "-" -> Calculator.subtract(a, b);
            case "*" -> Calculator.multiply(a, b);
            case "/" -> Calculator.divide(a, b);
            case "sqrt" -> Calculator.sqrt(a);
            default -> throw new InvalidInputException("Невідома операція: " + operation);
        };
    }
}
