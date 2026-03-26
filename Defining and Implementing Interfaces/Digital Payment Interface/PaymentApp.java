public class PaymentApp {
    public static void main(String[] args) {
        Payment payment;

        payment = new UPI();
        payment.pay(500);

        payment = new CreditCard();
        payment.pay(1200);

        payment = new Wallet();
        payment.pay(300);
    }
}