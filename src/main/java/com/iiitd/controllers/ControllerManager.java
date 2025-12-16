package com.iiitd.controllers;

import com.iiitd.GuiMain;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.*;

// Singleton - Only one ControllerManager throughout program duration
// Since ControllerManager is Singleton, the scenes are loaded only once. So, they too are effectively singleton.
// Since the scenes are loaded only once, the constructors of the controller classes are called only once.
public class ControllerManager {
    private Stage stage;

    private final Map<String, Scene> sceneMap;
    private final Map<String, Controller> controllerMap;

    private static ControllerManager instance;

    public static ControllerManager getInstance() {
        if (ControllerManager.instance == null) {
            ControllerManager.instance = new ControllerManager();
        }

        return ControllerManager.instance;
    }

    private ControllerManager() {
        sceneMap = new HashMap<>();
        controllerMap = new HashMap<>();

        try {
            makeScene("menu","menu.fxml");
            makeScene("order", "orders.fxml");
            makeScene("navigation", "navigation.fxml");
        } catch (IOException e) {
            System.out.println("IO Exception occurred while instantiating ControllerManager.");
        }
    }

    private void makeScene(String id, String path) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GuiMain.class.getResource(path));

        sceneMap.put(id, new Scene(fxmlLoader.load()) );
        controllerMap.put(id, fxmlLoader.getController() );
    }

    public void setObservableLists() {
        MenuController menuController = (MenuController) controllerMap.get("menu");
        menuController.setObservableList();

        OrderController orderController = (OrderController) controllerMap.get("order");
        orderController.setObservableList();
    }

    public void setScene(String id) {
        stage.setScene(sceneMap.get(id));
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public Stage getStage() {
        return stage;
    }
}
