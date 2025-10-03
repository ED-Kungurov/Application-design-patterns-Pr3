public class PostDelivery implements Delivery {
    @Override
    public void Deliv(Order order){
        System.out.println(order + " доставлен в постомат");
    };
}
