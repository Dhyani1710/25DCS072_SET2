package kitchen.model;

public class DineInCounter extends Counter {

    public DineInCounter(String[] items, DaySales sale) {
        super("Dine-in ", items, sale);
    }

    @Override
    public int extracharge() {
        return 20;
    }
}
