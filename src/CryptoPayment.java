public class CryptoPayment implements Payable, Refundable{
    @Override
    public void pay(double amount) {
        System.out.println("Paid: $" + amount + "Using CRYPTO!!");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunded: $" + amount + "Using CRYPTO");
    }
}
