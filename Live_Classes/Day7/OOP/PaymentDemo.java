
package OOP;

interface PaymentMethod {
    boolean pay(double amt);
}
class UPIPayment implements PaymentMethod {
    private final String upiId;

    UPIPayment(String upiId) {
        this.upiId = upiId;
    }
    public boolean pay(double amt) {
        System.out.println("Paid Rs " + amt + " via UPI with UPI ID " + upiId);
        return true;
    }
}
class CardPayment implements PaymentMethod {
    private final String cardNo;
    CardPayment(String cardNo) {
        this.cardNo = cardNo;
    }
    public boolean pay(double amt) {
        System.out.println("Paid Rs " + amt + " via Card with Card no. " + cardNo);
        return true;
    }
}
class COD implements PaymentMethod {
    public boolean pay(double amt) {
        System.out.println("Paid Rs " + amt + " Cash on Delivery");
        return true;
    }
}
class Wallet implements PaymentMethod {
    public boolean pay(double amt) {
        System.out.println("Paid Rs " + amt + " With Wallet");
        return true;
    }
}

class Checkout {
    void placeOrder(double t, PaymentMethod m) {
        if (m.pay(t)) {
            System.out.println("Order Confirmed");
        }
        else {
            System.out.println("Order not Confirmed");
        }
    }
}

public class PaymentDemo {

  void main() {
        Checkout chkt = new Checkout();
        chkt.placeOrder(439.0, new UPIPayment("Alisha"));
        chkt.placeOrder(0, new CardPayment("2469"));
        chkt.placeOrder(451.0, new COD());
      chkt.placeOrder(1707.0, new Wallet());

    }
}