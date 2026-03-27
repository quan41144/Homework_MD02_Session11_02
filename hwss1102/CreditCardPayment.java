package hwss1102;

public class CreditCardPayment extends Payment implements Refundable{
    public CreditCardPayment(int amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Đang thực hiện thanh toán bằng Credit Card");
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn trả tiền vào Credit Card với amount = " + getAmount());
    }
}
