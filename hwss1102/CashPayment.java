package hwss1102;

public class CashPayment extends Payment{
    public CashPayment(int amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Đang thực hiện thanh toán bằng tiền mặt");
        printAmount();
    }
}
