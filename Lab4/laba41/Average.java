package laba41;

public class Average {
    public static void main(String[] args) {
        Object[] arr = {1,5,8,5};
        int sum = 0;
        int count = 0;

        try {
            for (int i = 0; i < arr.length; i++) {
                if (!(arr[i] instanceof Number)) {
                    throw new NumberFormatException("Элемент не является числом: " + arr[i]);
                }
                sum += ((Number) arr[i]).intValue();
                count ++;
            }

            double average = (double) sum / count;
            System.out.println("Среднее арифметическое: " + average);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: выход за границы массива!");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Непредвиденная ошибка: " + e);
        }
    }
}

