package laba63;

public class MainStore {
    public static void main(String[] args) {
        SalesManager manager = new SalesManager();

        manager.addSale("Хлеб", 40);
        manager.addSale("Молоко", 70);
        manager.addSale("Хлеб", 40);
        manager.addSale("Сок", 120);
        manager.addSale("Хлеб", 40);

        manager.printSales();

        System.out.println("Общая сумма: " + manager.totalSum());
        System.out.println("Самый популярный товар: " + manager.mostPopular());
    }
}