package kitchen.model;

public class OnlineCounter extends Counter {

    public OnlineCounter(String[] items, DaySales sale) {
        super("Online ", items, sale);
    }

    @Override
    public int extracharge() {
        return 40;
    }
}
