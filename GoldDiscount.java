public class GoldDiscount implements IDiscount {
    @Override
    public void calculatedis(double sum) {
        System.out.println("sum = " + sum * 0.7);
    }
}
