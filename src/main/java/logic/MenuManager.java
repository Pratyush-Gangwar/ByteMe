package logic;

import domain.menu.MenuItem;
import domain.orders.Cart;
import domain.orders.Order;
import javafx.collections.ObservableList;

import java.io.Serializable;
import java.util.*;
import java.util.List;

public class MenuManager implements Serializable {
    private final CollectionAdaptor<MenuItem> menuItemSetAdapator; // uniqueness
    private static MenuManager instance; // singleton

    public static MenuManager getInstance() {
        if (MenuManager.instance == null) {
            MenuManager.instance = new MenuManager();
        }

        return MenuManager.instance;
    }

    public static void setInstance(MenuManager menuManager) {
        MenuManager.instance = menuManager;
    }

    private MenuManager() {
        menuItemSetAdapator = new CollectionAdaptor<>(new TreeSet<>()); // uniqueness and order
    }

    public void addMenuItem(MenuItem menuItem) {
        menuItemSetAdapator.add(menuItem);
    }

    public Set<Order> removeMenuItem(MenuItem menuItem) {
        menuItemSetAdapator.remove(menuItem);

        Set<Order> deniedOrders = new HashSet<>();

        OrderManager orderManager = OrderManager.getInstance();
        for(Order order : orderManager.getCurrentOrders()) {
            Cart cart = order.getCart();

            if (cart.containsItem(menuItem)) {
                orderManager.denyOrder(order);
                deniedOrders.add(order);
            }
        }

        return deniedOrders;
    }

    public Set<MenuItem> getAllItems() {
        return (Set<MenuItem>) menuItemSetAdapator.getCollection();
    }

    public ObservableList<MenuItem> getObservableList() {
        return menuItemSetAdapator.getObservableList();
    }

    public CollectionAdaptor<MenuItem> getCollectionAdaptor() {
        return menuItemSetAdapator;
    }

    public MenuItem getItemByID(int itemID) {
        for(MenuItem menuItem : getAllItems()) {
            if (menuItem.getItemID() == itemID) {
                return menuItem;
            }
        }

        return null;
    }

    public void updateItemName(MenuItem menuItem, String name) {
        // When the name of MenuItem is changed, the order of MenuItem is not changed in the TreeSet
        // We must reinsert it in the TreeSet for changes to occur (remove and then add again)

        // Change -> Remove -> Add
        // When MenuItem was inserted, it had name1 and hash1. In the TreeSet, the associated hash-index at which it is stored is hash1.
        // When its name was changed, it had name2 and hash2. However, hash1 in the TreeSet still stores a reference to this object. And so, changes in the name are reflected
        // When TreeSet.remove() is called, it searches for hash2 (in accordance to the new name2). But the item is stored at hash1 and so it can't find it
        // And so, .remove() does nothing. And .add() adds a duplicate entry.

        // Therefore, we must first remove the item, then change it, then add it again
        menuItemSetAdapator.remove(menuItem);
        menuItem.setName(name);
        menuItemSetAdapator.add(menuItem);
    }

    public Set<MenuItem> getItemsByKeyword(String keyword) {
        Set<MenuItem> result = new TreeSet<>();
        keyword = keyword.toLowerCase();

        for(MenuItem menuItem : getAllItems()) {
            String name = menuItem.getName().toLowerCase();
            if (name.contains(keyword)) {
                result.add( menuItem );
            }
        }

        return result;
    }

    public List<MenuItem> getItemsSortedByPrice(double lowerPrice, double higherPrice, boolean isAscending) {
        List<MenuItem> result = new ArrayList<>();

        for(MenuItem menuItem : getAllItems()) {
            if (lowerPrice <= menuItem.getPrice() && menuItem.getPrice() <= higherPrice) {
                result.add(menuItem);
            }
        }

        Collections.sort(result, new PriceComparator(isAscending));
        return result;
    }

    public Set<MenuItem> getItemsByCategory(String category) {
        Set<MenuItem> result = new TreeSet<>();

        for(MenuItem menuItem : getAllItems()) {
            if (menuItem.getCategory().equalsIgnoreCase(category)) {
                result.add(menuItem);
            }
        }

        return result;
    }
}
