package logic;

import domain.menu.MenuItem;

import java.io.Serializable;
import java.util.Comparator;

public class PriceComparator implements Comparator<MenuItem>, Serializable {

    private final boolean isAscending;

    public PriceComparator(boolean isAscending) {
        this.isAscending = isAscending;
    }

    @Override
    public int compare(MenuItem o1, MenuItem o2) {
        if (isAscending) {
            return Double.compare(o1.getPrice(), o2.getPrice());
        }

        else {
            return Double.compare(o2.getPrice(), o1.getPrice());
        }

    }
}
