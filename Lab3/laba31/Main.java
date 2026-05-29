package laba31;
public class Main {
    public static void main(String[] args) {

        HashTable<String, Integer> table = new HashTable<>();

        table.put("max", 67);
        table.put("egor", 45);
        table.put("maria", 41);
        table.put("elena", 35);


        table.printTable();
        System.out.println(table.size());
        System.out.println(table.isEmpty());


        System.out.println(table.get("max"));
        System.out.println(table.get("maria"));

        table.remove("egor");

        table.printTable();
        System.out.println(table.size());
        System.out.println(table.isEmpty());
    }
}