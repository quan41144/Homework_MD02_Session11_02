package hwss1102;

public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(int amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Đang thực hiện thanh toán bằng EWallet");
        printAmount();
    }

    @Override
    public void refund() {
        System.out.println("Đã hoàn tiền vào EWallet với amount = " + getAmount());
    }
}
