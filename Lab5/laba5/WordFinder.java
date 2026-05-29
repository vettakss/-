package laba5;
import java.util.regex.*;


public class WordFinder {
    public static void main(String[] args) {

        try {
            String text = "Hello wtyhsss hheee hr tyygf h";

            String letter = "h";

            if (letter.length() != 1) {
                System.out.println("Ошибка нужна однa буквa!");
                return;
            }

            letter = letter.toLowerCase();

            Pattern pattern = Pattern.compile(letter + "\\w*", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(text);

            System.out.println("Найденные слова:");
            while (matcher.find()) {
                System.out.println(matcher.group());
            }

        } catch (Exception e) {
            System.out.println("Ошибка при поиске слов: " + e.getMessage());
        }
    }
}
