package logic;

import domain.orders.Cart;
import domain.orders.Order;
import domain.orders.Status;
import domain.users.Customer;
import javafx.collections.ObservableList;

import java.io.Serializable;
import java.util.*;

public class OrderManager implements Serializable {
    private final List<Order> pastOrderList; // we need to maintain a certain sequence; only delivered, cancelled and denied orders
    private final CollectionAdaptor<Order> currentOrdersAdaptor; // only received, preparing, delivering orders

    private static OrderManager instance;

    public static OrderManager getInstance() {
        if (OrderManager.instance == null) {
            OrderManager.instance = new OrderManager();
        }

        return OrderManager.instance;
    }

    public static void setInstance(OrderManager orderManager) {
        OrderManager.instance = orderManager;
    }

    private OrderManager() {
        this.pastOrderList = new ArrayList<>();

        Queue<Order> queue = new PriorityQueue<>(new OrderComparator());
        this.currentOrdersAdaptor = new CollectionAdaptor<>( queue );
    }

    public void cancelOrder(Order order) {
        Customer customer = order.getCustomer();
        order.setStatus(Status.CANCELLED);

        customer.removeCurrentOrder(order);
        customer.addOrderToHistory(order);

        currentOrdersAdaptor.remove(order);
        pastOrderList.add(order);
    }

    public void denyOrder(Order order) {
        Customer customer = order.getCustomer();
        order.setStatus(Status.DENIED);

        customer.removeCurrentOrder(order);
        customer.addOrderToHistory(order);

        currentOrdersAdaptor.remove(order);
        pastOrderList.add(order);
    }

    public Order placeOrder(Cart cart) {
        Customer customer = cart.getCustomer();
        Order order = new Order(cart);

        customer.addCurrentOrder(order);
        currentOrdersAdaptor.add( order );
        return order;
    }

    public void deliverOrder(Order order) {
        Customer customer = order.getCustomer();
        order.setStatus(Status.DELIVERED);

        customer.removeCurrentOrder(order);
        customer.addOrderToHistory(order);

        currentOrdersAdaptor.remove(order);
        pastOrderList.add(order);
    }

    public Order getCurrentOrderByID(int orderID) {
        for(Order order : getCurrentOrders()) {
            if (order.getOrderID() == orderID) {
                return order;
            }
        }

        return null;
    }

    public Order getPastOrderByID(int orderID) {
        for(Order order : pastOrderList) {
            if (order.getOrderID() == orderID) {
                return order;
            }
        }

        return null;
    }

    public Queue<Order> getCurrentOrders() {
        return (Queue<Order>) currentOrdersAdaptor.getCollection();
    }

    public ObservableList<Order> getObservableList() {
        return currentOrdersAdaptor.getObservableList();
    }

    public CollectionAdaptor<Order> getCollectionAdaptor () {
        return currentOrdersAdaptor;
    }

    public List<Order> getPastOrderList() {
        return pastOrderList;
    }

}
