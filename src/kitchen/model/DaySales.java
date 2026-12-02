package kitchen.model;

public class DaySales {

    private int bills = 0;
    private int total = 0;

    public synchronized int issueBill(int amount) {
        bills++;
        total += amount;
        return bills;
    }

    public synchronized int getBillCount() {
        return bills;
    }

    public synchronized int getTotal() {
        return total;
    }
}
