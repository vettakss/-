package laba63;
import java.util.*;

public class SalesManager {

    private TreeSet<Product> soldProducts = new TreeSet<>();

    public void addSale(String name, double price) {
        for (Product p : soldProducts) {
            if (p.name.equals(name)) {
                p.count++;
                return;
            }
        }
        soldProducts.add(new Product(name, price));
    }

    public void printSales() {
        System.out.println("Список проданных товаров:");
        for (Product p : soldProducts) {
            System.out.println(p);
        }
    }

    public double totalSum() {
        double sum = 0;
        for (Product p : soldProducts) {
            sum += p.price * p.count;
        }
        return sum;
    }

    public Product mostPopular() {
        Product best = null;
        for (Product p : soldProducts) {
            if (best == null || p.count > best.count) best = p;
        }
        return best;
    }
}