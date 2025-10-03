import java.util.ArrayList;

public class Order {
    ArrayList<Product> products = new ArrayList<>();
    public Order(ArrayList<Product> products) {
        this.products = products;
    }
    public Order() {
    }
}
