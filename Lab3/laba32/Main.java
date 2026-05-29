package laba32;

public class Main {
    public static void main(String[] args) {
        BookHashTable library = new BookHashTable();

        library.put("978-5-17-118366-1",
                new Book("Преступление и наказание", "Ф. Достоевский", 3));

        library.put("978-5-389-07665-9",
                new Book("Мастер и Маргарита", "М. Булгаков", 4));
        library.printTable();

        Book b = library.get("978-5-389-076655-9");
        if (b != null) {
            System.out.println("Найдена книга: " + b);
        }


        library.remove("978-5-17-118366-1");

        System.out.println("Всего книг в таблице: " + library.size());
        library.printTable();
    }
}
