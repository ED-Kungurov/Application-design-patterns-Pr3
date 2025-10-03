import java.util.ArrayList;

public class CalculateSum {
    static double sum = 0;
    static double calculate(ArrayList<Product> arr) {
        for (Product i : arr) {
            sum += i.price;
        }
        return sum;
    }
    static double getSum(){
        return sum;
    }
}
