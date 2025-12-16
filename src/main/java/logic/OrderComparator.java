package logic;

import domain.orders.Order;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Comparator;

public class OrderComparator implements Comparator<Order>, Serializable {

    @Override
    public int compare(Order o1, Order o2) {
        int vipComparisionResult = Boolean.compare(o2.getCustomer().isVIP(), o1.getCustomer().isVIP());
        if (vipComparisionResult != 0) {
            return vipComparisionResult;
        }

        return o1.getOrderTime().compareTo(o2.getOrderTime());
    }
}
