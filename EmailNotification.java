public class EmailNotification implements INotification {
    static String message = "your order has been accepted";
    @Override
    public void SendNotification(String message){
        EmailNotification.message = message;
    };
}
