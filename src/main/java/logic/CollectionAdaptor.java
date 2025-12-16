package logic;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.Serializable;
import java.util.Collection;

// ObservableList isn't Serializable
// transient prevents it from being Serialized

// GuiMain ->  CommandLineMain -> load()
// When MenuManager is deserialized, SetAdaptor is also deserialized
// SetAdaptor itself deserializes Set. But it doesn't deserialize ObservableList
// The ObservableList is set to null
// So, we manually create the observableList and then sync() it with the set after deserializing MenuManager

public class CollectionAdaptor<T> implements Serializable {
    private final Collection<T> collection;
    private transient ObservableList<T> observableList;

    public CollectionAdaptor(Collection<T> collection) {
        this.collection = collection;
        observableList = FXCollections.observableArrayList();
    }

    public void createObservableList() {
        observableList = FXCollections.observableArrayList();
    }

    public void sync() {

        try {
            Platform.runLater(() -> {
                observableList.setAll(collection);
            });
        } catch (IllegalStateException ignored) {

        }
    }

    public void add(T item) {
        collection.add(item);
        sync();
    }

    public void remove(T item) {
        collection.remove(item);
        sync();
    }

    public void clear() {
        collection.clear();
        Platform.runLater( () -> {
            observableList.clear();
        } );
    }

    public Collection<T> getCollection() {
        return collection;
    }

    public ObservableList<T> getObservableList() {
        return observableList;
    }
}
