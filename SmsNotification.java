public class SmsNotification implements INotification {
    String message = "your order has been accepted";
    @Override
    public void SendNotification(String message) {
        System.out.println(message);
    }
}
