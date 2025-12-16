package domain.menu;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class MenuItem implements Comparable<MenuItem>, Serializable, Cloneable {
    private static int nextItemID = 1;

    private final int itemID;
    private String name;
    private double price;
    private Availablity availability;
    private String category;

    private Set<String> reviews;

    public MenuItem(String name, double price, String category, Availablity availability) {
        this.availability = availability;
        this.name = name;
        this.price = price;
        this.category = category;
        this.reviews = new HashSet<>();

        this.itemID = MenuItem.nextItemID;
        MenuItem.nextItemID++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Availablity getAvailability() {
        return availability;
    }

    public void setAvailability(Availablity availability) {
        this.availability = availability;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public static void setNextItemID(int nextItemID) {
        MenuItem.nextItemID = nextItemID;
    }

    public static int getNextItemID() {
        return MenuItem.nextItemID;
    }

    public int getItemID() {
        return itemID;
    }

    public void addReview(String review) {
        reviews.add(review);
    }

    public Set<String> getReviews() {
        return reviews;
    }

    @Override
    public MenuItem clone() {
        try {
            return (MenuItem) super.clone();
        } catch (CloneNotSupportedException e) {
            System.out.println("Error while cloning MenuItem");
        }

        return null;
    }

    @Override
    public String toString() {
        return "Item ID: " + itemID + " Item: " + name + " Price: " + price + " Category: " + category + " Availability: " + availability;
    }

    public String toStringWithReviews() {
        String res = "";
        res += "Item ID: " + itemID + " Item: " + name + " Price: " + price + " Category: " + category + " Availability: " + availability + "\n";
        res += "Reviews: \n";

        for(String review : reviews) {
            res += review + "\n";
        }

        return res;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        MenuItem menuItem = (MenuItem) o;
        return name.equals(menuItem.name); // only name matters
    }

    @Override
    public int hashCode() {
        return itemID;
    }

    @Override
    public int compareTo(MenuItem other) {
        return this.name.compareTo(other.name);
    }

    // comparator for ordering on price
    // comparable for ordering via name
}
