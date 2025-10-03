public class SilverDiscount implements IDiscount {
    @Override
    public void calculatedis(double sum) {
        System.out.println("sum = " + sum * 0.8);
    }
}
