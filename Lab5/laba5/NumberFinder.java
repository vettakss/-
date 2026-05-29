package laba5;
import java.util.regex.*;

public class NumberFinder {
    public static void main(String[] args) {
        try {
            String text = "price $1.23 and 1 ghgh 56.3";

            Pattern pattern = Pattern.compile("\\d+(\\.\\d+)?");

            Matcher matcher = pattern.matcher(text);

            while (matcher.find()) {
                System.out.println(matcher.group());
            }

        } catch (Exception e) {
            System.out.println("Ошибка при поиске чисел: " + e.getMessage());
        }
    }
}
