public class PaymentGatewayApp {
    public static void main(String[] args) {

        PaymentProcessor p1 = new UPIProcessor();
        p1.pay(500);
        p1.refund(200); // uses default

        PaymentProcessor p2 = new CreditCardProcessor();
        p2.pay(1000);
        p2.refund(300); // uses default

        PaymentProcessor p3 = new WalletProcessor();
        p3.pay(700);
        p3.refund(400); // uses overridden version
    }
}