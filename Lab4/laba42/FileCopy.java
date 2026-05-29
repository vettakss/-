package laba42;
import java.io.*;

public class FileCopy{
    public static void main(String[] args) {

        FileInputStream input = null;
        FileOutputStream output = null;

        try {
            input = new FileInputStream("input.txt");
            output = new FileOutputStream("output.txt");
            int byteData;
            while ((byteData = input.read()) != -1) {
                output.write(byteData);
            }

            System.out.println("Файл успешно скопирован!");

        } catch (FileNotFoundException e) {
            System.out.println("Ошибка доступа к файлу: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Ошибка при чтении/записи файла: " + e.getMessage());
        }
        finally {
            try {

                if (input != null) input.close();
                if (output != null) output.close();
            } catch (IOException e) {
                System.out.println("Ошибка при закрытии файла!");
            }
        }
    }
}