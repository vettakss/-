package laba43;

public class Main {
    public static void main(String[] args) {

        MathOperations calculator = new MathOperations();

        try {
            System.out.println("3 + 5 = " + calculator.calculate(3, 0, "/"));
            System.out.println("10 % 3 = " + calculator.calculate(10, 3, "%"));
        }
        catch (CustomUnsupportedOperationException | ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
            ExceptionLogger.logException(e);
        }

        System.out.println("Программа завершена.");
    }
}