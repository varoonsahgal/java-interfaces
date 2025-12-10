//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // DOes this line of code create an OBJECT??    Payable payment;
        // NO, it just creates a variable of type Payment
        // which we use as a reference variable to POINT to CRYPTO and Credit Card objects!!

        //also why does this line NOT work : Payable payment = new Payable();
        // Because we can NOT create an OBJECT of an INTERFACE, and Payable is an INTERFACE
        // remember: an INTERFACE is meant to be ABSTRACT


        Payable payment;

        payment = new CreditCardPayment();
        payment.pay(100);

        payment = new CryptoPayment();
        payment.pay(888);
    }
}