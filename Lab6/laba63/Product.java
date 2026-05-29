package laba63;
public class Product implements Comparable<Product> {
    String name;
    double price;
    int count;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.count = 1;
    }
    @Override
    public int compareTo(Product o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return name + " - " + price + " руб. (продано " + count + " раз)";
    }
}