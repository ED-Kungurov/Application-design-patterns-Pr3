public class KurerDelivery implements Delivery{
    @Override
    public void Deliv(Order order){
        System.out.println(order + " доставлен курьером");
    };
}
