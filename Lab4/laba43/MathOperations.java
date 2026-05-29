package laba43;

public class MathOperations {

    public double calculate(double a, double b, String operation)
            throws CustomUnsupportedOperationException {

        return switch (operation) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) throw new ArithmeticException("Деление на ноль!");
                yield a / b;
            }
            default -> throw new CustomUnsupportedOperationException(
                    "Операция '" + operation + "' не поддерживается!");
        };
    }
}