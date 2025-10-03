public class PickUpPointDelivery implements Delivery {
    @Override
    public void Deliv(Order order){
        System.out.println(order + " доставлен");
    };
}
