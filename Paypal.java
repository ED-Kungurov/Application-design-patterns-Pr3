public class Paypal implements IPayment{
    @Override
    public void getPayment(Double amount) {
        System.out.println("Оплата прошла чепрез PayPal");
    }
}

