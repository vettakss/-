package laba5;
import java.util.regex.*;


public class PasswordValidator {
    public static void main(String[] args) {

        try {

            String password = "qWerty12345";
            Pattern pattern = Pattern.compile("^(?=.*[A-Z])(?=.*\\d)[A-Za-z0-9]{8,16}$");
            Matcher matcher = pattern.matcher(password);

            if (matcher.matches()) {
                System.out.println("Пароль корректен!");
            } else {
                System.out.println("Пароль НЕ соответствует требованиям!");
            }

        } catch (Exception e) {
            System.out.println("Ошибка при проверке пароля: " + e.getMessage());
        }
    }
}

