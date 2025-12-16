package com.iiitd.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class NavigationController extends Controller {
    @FXML
    protected void menuBtnClick() {
        ControllerManager.getInstance().setScene("menu");
    }

    @FXML
    protected void ordersBtnClick() {
         ControllerManager.getInstance().setScene("order");
    }
}
