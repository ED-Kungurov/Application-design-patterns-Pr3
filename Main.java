import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Product vololo = new Product(11);
        Product chips = new Product(12);
        Product coca_cola = new Product(13);
        Order list = new Order();
        list.products.add(vololo);
        list.products.add(chips);
        list.products.add(coca_cola);
        CalculateSum.calculate(list.products);
        System.out.println(CalculateSum.getSum());
        GoldDiscount discount = new GoldDiscount();
        discount.calculatedis(CalculateSum.getSum());
        System.out.println("Choose the way to deliver: courier 1 . Post 2 . PickUp 3");
        Scanner scanner = new Scanner(System.in);
        int res = scanner.nextInt();
        Delivery delivery = null;
        if(res == 1){
            delivery = new KurerDelivery();
        }else if(res == 2){
            delivery = new PostDelivery();
        }else if(res == 3){
            delivery = new PickUpPointDelivery();
        }else{
            System.out.println("Error");
        }
        delivery.Deliv(list);
    }
}
