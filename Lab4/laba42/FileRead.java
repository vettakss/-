package laba42;

import java.io.*;

public class FileRead {
    public static void main(String[] args) {

        try (FileInputStream input = new FileInputStream("input.txt");
             FileOutputStream output = new FileOutputStream("output.txt")) {

            int data;
            while ((data = input.read()) != -1) {
                output.write(data);
            }

            System.out.println("Копирование завершено успешно!");

        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл не найден!");
        } catch (IOException e) {
            System.out.println("Ошибка чтения/записи: " + e.getMessage());
        }
    }
}