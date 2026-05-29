package laba5;
import java.util.regex.*;

public class UpperAfterLower {
    public static void main(String[] args) {

        try {
            String text = "I saw aBc and tY in the text but not Ab or a-b.";

            Pattern pattern = Pattern.compile("([a-z][A-Z])");
            Matcher matcher = pattern.matcher(text);


            String result = matcher.replaceAll("!$1!");

            System.out.println("Исходный текст:");
            System.out.println(text);
            System.out.println("\nРезультат:");
            System.out.println(result);

        } catch (Exception e) {
            System.out.println("Ошибка при обработке текста: " + e.getMessage());
        }
    }
}
