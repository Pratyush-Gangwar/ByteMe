## Assumptions (from Assignment 3)
- User accounts and admin account already exist. There is no registration feature. You must log into an existing account.
    - Email, Password
    - sayori@iiitd.ac.in, rainclouds
    - monika@iiitd.ac.in, our reality
    - yuri@iiitd.ac.in, knives
    - natsuki@iiitd.ac.in, cupcakes
    - admin@iiitd.ac.in, admin


- Name and category are Strings. Price is a double. Availability is an enum with two options - AVAILABLE and UNAVAILABLE
- To update/remove a menu item, you must provide its ID.
- You can modify the name, category, price and availability of an item.
- While updating the availability, you must specify the exact enum member with capitalization.


- Menu Items are printed in alphabetical order, not in the order of their IDs.


- When an order is cancelled/denied/delivered, it is removed from the global current order queue visible to the admin and the current order list visible to the customer. 
- It is placed in the global past order list (not visible to the admin) and the personal past order list of the customer (visible to the customer).


- The daily sales report has three statistics - total sales, total number of orders and most popular item.
- It assumes that all orders are prepaid.
- It includes orders in the global current queue. It includes orders in the global past order list which were DELIVERED. 
- It does not consider past orders which were denied or cancelled.
- The above criterion is applicable to all three statistics.


- Search by keyword and category are case-insensitive.
- Search by price requests and upper and lower bounds on the prices.


- UNAVAILABLE items cannot be added to the cart
- You can only check out or view total for a non-empty cart


- You can only cancel an order that is still in the RECEIVING state. An order in the PREPARING/DELIVERING/DELIVERED/DENIED/CANCELLED cannot be cancelled.
- Only RECEIVED/PREPARING/DELIVERING orders show up in the customer's current orders list.
- Only DELIVERED/CANCELLED/DENIED orders show up in the customer's past orders list.
- You can give reviews for any menu item, not just the ones that you ordered

## GUI (from Assignment 4)
I have used JavaFX for my GUI. I had to use multi-threading to run the CLI and GUI parallelly. This is because the launch() method of javafx.Application class internally calls start(). After start() finishes, it executes the event-handler loop. CommandLineMain.main has a while-true loop which would prevent start() from ever finishing execution. As a result, the event-handlers in launch() will never be executed. So, CommandLineMain.main() and start() must be executed on different threads.

I have a CollectionAdaptor class. It has a Collection and an ObservableList. Anytime you add/remove an object to the Collection, the corresponding object is added to/removed from the ObservableList. This ensures that the two remain in sync.

My MenuManager and OrderManager classes use CollectionAdaptors for TreeSet and PriorityQueue respectively. I set the ObservableList used by ListView in Menu screen and Order screen to the ObservableList used by the CollectionAdaptors in MenuManager and OrderManager respectively. It ensures that any additions/removals from the CLI (handled by the MenuManager and OrderManager) are reflected in the GUI.

However, if you make a change to an object in the Collection, it is not synced with the ObservableList because you are bypassing the CollectionAdaptor mechanism. Instead, I've provided a Refresh button on the screens which calls refresh() method on the ObservableList associated with the ListView which updates the ListView. 

The ControllerManager class is used to manage different screens. Only one ControllerManager throughout program duration. Since ControllerManager is Singleton, the scenes are loaded only once. So, they too are effectively singleton. Since the scenes are loaded only once, the constructors of the controller classes are called only once.

## Serialization (from Assignment 4)
Serialization is recursive. All class-level attributes of a class are serialized automatically. If multiple objects refer to the same object, it is serialized only once. If objects have circular reference, those do not result in infinite loops.

I have used FileOutputStream and ObjectOutputStream to save the states of my objects into a file. FileOutputStream overwrites pre-existing file content so each time the state is saved, the previous content is lost. 

Since serialization is recursive, we only have to serialize the manager classes the manager classes contain references to all objects in the program. Text UI classes, GUI controllers, both Main classes, Util class, Scanners are not serialized since they do not have state-dependent data and are merely logic classes.

The ObservableLists in CollectionAdaptors cannot be serialized and are marked as transient.

Objects must be deserialized in the order they were serialized. Since deserialization is recursive, we only have to deserialize the manager classes. The manager classes contain references to all objects in the program.

Before load() by CommandLineMain was called, GuiMain constructed the ControllerManager which called the FXMLLoaders which constructed the MenuController. MenuController's constructor constructed MenuManager. Since the MenuManager was freshly constructed, its CollectionAdaptor.ObservableList was empty. MenuController's initialize() set the ListView's ObservableList to be this empty CollectionAdaptor.ObservableList.

Back here in load(), during deserialization of MenuManager and its CollectionAdaptor, ObservableList wasn't deserialized and set to null. So, we create a new ObservableList and assign it CollectionAdaptor.ObservableList. The new CollectionAdaptor.ObservableList is empty so we sync the CollectionAdaptor.ObservableList with the CollectionAdaptor.Collection.

But MenuController.ListView.ObservableList is still that old empty ObservableList from when it was first constructed. We must update it to the new CollectionAdaptor.ObservableList.

## JUnit (from Assignment 4)
Before the start of LoginTest, I have added a test user to the UserManager. At the end of LoginTest, I removed that test user from the UserManager. 

I checked if the return value of UserManager.getUserByEmail() is null for an invalid email. If the email is valid, I have checked if the return value of UserManager.getUserByEmail() is not-null. I have checked if the return value of User.login() for an invalid password is false and that for a valid password is true.

I have a ByteArrayOutputStream in LoginTest. Before each test in LoginTest, I set System.out to a new PrintStream constructed from this ByteArrayOutputStream. At the end of each test, I restore System.out to its original value.

In the landingUIAttemptLoginContainsOutputForInput() method, I create a new ByteArrayInputStream from the bytes of the input string. Then, System.in is set to a new InputStream constructed from this ByteArrayInputStream. I initialize the LandingUI with a new Scanner constructed from System.In. The attemptLogin() method of the LandingUI is called which checks if the test PrintStream contains the specified output. At the end of each test, I restore System.in to its original value. I also delete the Singleton instance of the LandingUI to get rid of the Scanner associated with the Singleton instance.

I test if giving an invalid email prints "Invalid credentials", giving an invalid password prints "Invalid credentials" and if giving both a valid email and password doesn't print "Invalid credentials".

Before the start of OrderTest, I have added a test user to the UserManager and a test item to MenuManager. The availability of this item is set to UNAVAILABLE. At the end of OrderTest, I removed that test user from the UserManager and the test item from MenuManager.

I checked if using Cart.addItem() on UNAVAILABLE item doesn't work by checking if the return value of Cart.containsItem() is false. If the item is AVAILABLE, I have checked if the return value of Cart.containsItem() is true for Cart.addItem().

I checked if adding an UNAVAILABLE item to the Cart prints "Item unavailable" and that adding an AVAILABLE item doesn't print "Item unavailable".