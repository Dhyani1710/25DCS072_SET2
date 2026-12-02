package kitchen.app;

import kitchen.model.Counter;
import kitchen.model.DaySales;
import kitchen.model.DineInCounter;
import kitchen.model.OnlineCounter;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        DaySales sale = new DaySales();

        String[] dineitems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineitems = {"Soup", "Pasta", "Burger", "Pizza"};

        Counter[] counters = {
            new DineInCounter(dineitems, sale),
            new OnlineCounter(onlineitems, sale)
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        System.out.println("---- Day summary ----");

        int totalReject = 0;

        for (int i = 0; i < counters.length; i++) {

            System.out.println(counters[i].getName()
                    + ": " + counters[i].getBill()
                    + " bill(s), "
                    + counters[i].getReject()
                    + " rejected, Rs. "
                    + counters[i].getAmount());

            totalReject += counters[i].getReject();
        }

        System.out.println("Total bills: " + sale.getBillcount());
        System.out.println("Rejected: " + totalReject);
        System.out.println("Day total: Rs. " + sale.getTotal());
    }
}
