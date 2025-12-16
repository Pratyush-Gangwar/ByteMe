package com.iiitd.controllers;

import domain.orders.Order;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import logic.OrderManager;

public class OrderController extends Controller {
    @FXML
    private ListView<Order> guiOrdersList;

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
        guiOrdersList.refresh();
    }

    public void setObservableList() {
        OrderManager orderManager = OrderManager.getInstance();
        guiOrdersList.setItems(orderManager.getObservableList());
        guiOrdersList.refresh();
    }
}