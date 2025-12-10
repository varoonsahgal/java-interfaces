
//when you implement an interface that means that your current class
// must provide concreted definitions of the methods in the INTERFACE!!
public class CreditCardPayment implements Payable, Refundable{
    @Override
    public void pay(double amount) {
        System.out.println("Paid: $" + amount + "Using Credit Card");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refunded: $" + amount + "Using Credit Card");
    }
}
