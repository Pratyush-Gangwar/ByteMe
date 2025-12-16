package logic;

import domain.menu.MenuItem;
import domain.orders.Order;
import domain.orders.Status;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class StatisticsManager implements Serializable {
    private OrderManager orderManager;
    private static StatisticsManager instance;

    public static StatisticsManager getInstance(OrderManager orderManager) {
        if (StatisticsManager.instance == null) {
            StatisticsManager.instance = new StatisticsManager(orderManager);
        }

        return StatisticsManager.instance;
    }

    public static void setInstance(StatisticsManager statisticsManager) {
        StatisticsManager.instance = statisticsManager;
    }

    private StatisticsManager(OrderManager orderManager) {
        this.orderManager = orderManager;
    }

    public double calculateTotalSales() {
        double total = 0;
        // prepaid
        // no cancelled or denied
        for(Order order : orderManager.getPastOrderList()) {
            if (order.getStatus() == Status.DELIVERED) {
                total += order.getCart().calculateTotal();
            }
        }

        // only has received, preparing and delivering orders
        for(Order order : orderManager.getCurrentOrders()) {
            total += order.getCart().calculateTotal();
        }

        // if a current order is cancelled, total will change next time due to refunds

        return total;
    }

    public Map<MenuItem, Integer> findMostPopularItems() {
        Map<MenuItem, Integer> frequencies = new HashMap<>();

        // No cancelled or denied
        for(Order order : orderManager.getPastOrderList()) {
            if (order.getStatus() == Status.DELIVERED) {
                Map<MenuItem, Integer> orderItems = order.getCart().getCartItems();

                for(MenuItem menuItem : orderItems.keySet()) {
                    int previousFrequency = frequencies.getOrDefault(menuItem, 0);
                    frequencies.put( menuItem, previousFrequency + orderItems.get(menuItem) );
                }
            }
        }

        for(Order order : orderManager.getCurrentOrders()) {
                Map<MenuItem, Integer> orderItems = order.getCart().getCartItems();

                for(MenuItem menuItem : orderItems.keySet()) {
                    int previousFrequency = frequencies.getOrDefault(menuItem, 0);
                    frequencies.put(menuItem, previousFrequency + orderItems.get(menuItem));
                }
        }

        int maxFrequency = Integer.MIN_VALUE;
        for(MenuItem menuItem : frequencies.keySet()) {
            int frequency = frequencies.get(menuItem);
            if (frequency > maxFrequency) {
                maxFrequency = frequency;
            }
        }

        Map<MenuItem, Integer> result = new HashMap<>();
        for(MenuItem menuItem : frequencies.keySet()) {
            int frequency = frequencies.get(menuItem);
            if (frequency == maxFrequency) {
                result.put(menuItem, frequency);
            }
        }

        return result;
    }

    public int countTotalOrders() {
        return orderManager.getCurrentOrders().size() + orderManager.getPastOrderList().size();
    }

}
