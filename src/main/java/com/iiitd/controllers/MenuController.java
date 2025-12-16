package com.iiitd.controllers;

import domain.menu.MenuItem;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import logic.MenuManager;

// When you add/remove items, changes are reflected in real-time in the GUI
// When you change the name of a MenuItem, changes are reflected in real-time since that internally removes and then adds the item again
// This is because the CollectionAdaptor syncs the ObservableList with the Collection when add/remove happen

// But all other changes - price, availability, category, etc. - require a manual refresh
// This is because updating the attribute of an item in the ObservableList doesn't use add/remove operations
// The CollectionAdaptor only syncs changes on add/remove
// So, we need to use refresh() to reflect changes in the ObservableList. They are not reflected in real-time.

public class MenuController extends Controller {
    @FXML
    private ListView<MenuItem> guiMenuList;

    @FXML
    public void initialize() {
        setObservableList();
    }

    @FXML
    protected void backBtnClick() {
        ControllerManager.getInstance().setScene("navigation");
    }

    @FXML
    protected void refreshBtnClick() {
        guiMenuList.refresh();
    }

    public void setObservableList() {
        MenuManager menuManager = MenuManager.getInstance();
        guiMenuList.setItems(menuManager.getObservableList());
        guiMenuList.refresh();
    }
}