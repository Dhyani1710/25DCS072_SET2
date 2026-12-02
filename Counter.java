package kitchen.model;

public abstract class Counter implements Runnable {

    private String name;
    private String[] items;
    private DaySales sale;

    private int bill = 0;
    private int reject = 0;
    private int amount = 0;

    public Counter(String name, String[] items, DaySales sale) {
        this.name = name;
        this.items = items;
        this.sale = sale;
    }

    public abstract int extracharge();

    public void run() {
        for (int i = 0; i < items.length; i++) {

            try {
                int price = Menu.price(items[i]);
                price = price + extracharge();

                Thread.sleep(50);

                int billno = sale.issuebill(price);
                bill++;
                amount = amount + price;

                System.out.println(String.format("B%02d", billno)
                        + " " + name + " " + items[i]
                        + " " + "Rs. " + price);
            }

            catch (ItemUnavailableException e) {
                reject++;

                System.out.println(name + " Rejected: " + e.getMessage());
            }

            catch (InterruptedException e) {
                System.out.println("Thread interrupted");
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBill() {
        return bill;
    }

    public int getReject() {
        return reject;
    }

    public int getAmount() {
        return amount;
    }
}
