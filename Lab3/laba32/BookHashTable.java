package laba32;
import java.util.LinkedList;

public class BookHashTable {

    private static class Entry {
        String key;
        Book value;

        Entry(String key, Book value) {
            this.key = key;
            this.value = value;
        }
    }



    private LinkedList<Entry>[] table;
    private int size;


    @SuppressWarnings("unchecked")
    public BookHashTable() {
        table = new LinkedList[5];
        size = 0;
    }



    private int hash(String key) {
        return Math.abs(key.hashCode()) % table.length;
    }



    public void put(String isbn, Book book) {
        int index = hash(isbn);

        if (table[index] == null) {
            table[index] = new LinkedList<>();
        }

        for (Entry entry : table[index]) {
            if (entry.key.equals(isbn)) {
                entry.value = book;
                return;
            }
        }

        table[index].add(new Entry(isbn, book));
        size++;
    }


    public Book get(String isbn) {
        int index = hash(isbn);
        if (table[index] == null) return null;

        for (Entry entry : table[index]) {
            if (entry.key.equals(isbn)) return entry.value;
        }
        return null;
    }



    public void remove(String isbn) {
        int index = hash(isbn);
        if (table[index] == null) return;

        boolean removed = table[index].removeIf(entry -> entry.key.equals(isbn));

        if (removed) {
            size--;
        }

    }



    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void printTable() {
        for (int i = 0; i < table.length; i++) {
            System.out.print("[" + i + "]: ");
            if (table[i] != null) {
                for (Entry e : table[i]) {
                    System.out.print("(" + e.key + ": " + e.value + ") ");
                }
            }
            System.out.println();
        }
    }
}