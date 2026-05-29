package laba5;
import java.util.regex.*;


public class IPValidator {
    public static void main(String[] args) {


        try {

            String ip = "123.13.234.123";

            String ipPattern =
                    "^((25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]?\\d)\\.){3}"
                            + "(25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]?\\d)$";

            Pattern pattern = Pattern.compile(ipPattern);
            Matcher matcher = pattern.matcher(ip);

            if (matcher.matches()) {
                System.out.println("IP-адрес корректен!");
            } else {
                System.out.println("Некорректный IP-адрес!");
            }

        } catch (Exception e) {
            System.out.println("Ошибка при проверке IP-адреса: " + e.getMessage());
        }
    }
}
