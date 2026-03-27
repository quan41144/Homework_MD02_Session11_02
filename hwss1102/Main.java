package hwss1102;

public class Main {
    public static void main(String[] args) {
        Payment[] payments = {
                new CashPayment(100000),
                new CreditCardPayment(150560),
                new EWalletPayment(36660)
        };
        for (Payment payment : payments) {
            payment.pay();
            if (payment instanceof Refundable) {
                ((Refundable) payment).refund();
            }
        }
    }
}
