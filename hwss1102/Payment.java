package hwss1102;

public abstract class Payment {
    private int amount;

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
    public Payment(int amount) {
        this.amount = amount;
    }
    public abstract void pay();
    public void printAmount() {
        System.out.println("Amount: " + amount);
    }
}
