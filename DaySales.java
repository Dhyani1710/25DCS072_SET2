package kitchen.model;

public class DaySales {

    private int billcount = 0;
    private int total = 0;

    public synchronized int issuebill(int amount) {

        billcount++;
        total = total + amount;

        return billcount;
    }

    public synchronized int getBillcount() {
        return billcount;
    }

    public synchronized int getTotal() {
        return total;
    }

}
