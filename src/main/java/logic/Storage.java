package logic;

import com.iiitd.controllers.ControllerManager;
import domain.menu.MenuItem;
import domain.orders.Order;

import java.io.*;

public class Storage {
    private String storageFilePath = "storage";
    private static Storage instance;

    public static Storage getInstance() {
        if (Storage.instance == null) {
            Storage.instance = new Storage();
        }

        return Storage.instance;
    }

    private Storage() {}

    // Serialization is recursive. All class-level attributes of a class are serialized automatically.
    // If multiple objects refer to the same object, it is serialized only once
    // If objects have circular reference, those do not result in infinite loops
    public void save() {

        // try-with-resources is recommended way
        // By default, FileOutputStream overwrites pre-existing file content
        try (FileOutputStream outFile = new FileOutputStream(storageFilePath);
             ObjectOutputStream outStream = new ObjectOutputStream(outFile)) {


            // since serialization is recursive, we only have to serialize the manager classes
            // the manager classes contain references to all objects in the program.

            // Text UI classes, GUI controllers, both Main classes, Util class, Scanners are not serialized
            // since they do not have state-dependent data and are merely logic classes
            outStream.writeObject(MenuManager.getInstance());
            outStream.writeObject(OrderManager.getInstance());
            outStream.writeObject(StatisticsManager.getInstance(OrderManager.getInstance()));
            outStream.writeObject(UserManager.getInstance());
            outStream.writeObject(MenuItem.getNextItemID());
            outStream.writeObject(Order.getNextOrderID());

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception occurred.");
        }
    }

    // Objects are deserialized recursively.
    // They must be deserialized in the order they were serialized
    public void load() {
        if (isFirstRun()) {
            return;
        }

        try (FileInputStream inFile = new FileInputStream(storageFilePath);
             ObjectInputStream inStream = new ObjectInputStream(inFile)) {


            // since deserialization is recursive, we only have to deserialize the manager classes
            // the manager classes contain references to all objects in the program
            MenuManager.setInstance( (MenuManager) inStream.readObject() );
            OrderManager.setInstance( (OrderManager) inStream.readObject() );
            StatisticsManager.setInstance( (StatisticsManager) inStream.readObject() );
            UserManager.setInstance( (UserManager) inStream.readObject() );
            MenuItem.setNextItemID( (Integer) inStream.readObject() );
            Order.setNextOrderID( (Integer) inStream.readObject() );

            CollectionAdaptor<MenuItem> menuItemCollectionAdaptor =  MenuManager.getInstance().getCollectionAdaptor();
            CollectionAdaptor<Order> orderCollectionAdaptor =  OrderManager.getInstance().getCollectionAdaptor();


            // even before load() was called, GuiMain constructed the ControllerManager which called the FXMLLoaders which constructed the MenuController
            // MenuController's constructor constructed MenuManager. CollectionAdaptor.ObservableList was empty.
            // MenuController's initialize() set the ListView's ObservableList to be this empty CollectionAdaptor.ObservableList


            // during deserialization of MenuManager and its CollectionAdaptor, ObservableList wasn't deserialized and set to null.
            // here, we create a new ObservableList and assign it CollectionAdaptor.ObservableList
            menuItemCollectionAdaptor.createObservableList();
            orderCollectionAdaptor.createObservableList();

            // the new CollectionAdaptor.ObservableList is empty
            // we sync the CollectionAdaptor.ObservableList with the CollectionAdaptor.Collection
            menuItemCollectionAdaptor.sync();
            orderCollectionAdaptor.sync();

            // but MenuController.ListView.ObservableList is still that old empty ObservableList from when it was first constructed.
            // we must update it to the new CollectionAdaptor.ObservableList
            ControllerManager.getInstance().setObservableLists();

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception occurred.");
        }
    }

    public boolean isFirstRun() {
        File file = new File(storageFilePath);
        return !file.exists();
    }
}
