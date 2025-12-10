public interface Refundable {
    void refund(double amount);

    default void logRefund() {
        System.out.println("Refund processed");
    }

    //if i add a new METHOD to an interface, then I IMMEDIATELY
    // break any existing classes that implement the interface
    // because any implementers of the interface must have a definition
    // for the new abstract method:
    // so, in Java 8 they introduced the default keyword which allows you to
    // provide a method implementation in an interface
    // what about abstract classes?  They always allowed us to have implementation
    // methods mixed with abstract with abstract methods!
    //abstract void logRefund2();
}
