package com.iiitd;

import com.iiitd.controllers.ControllerManager;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import logic.CommandLineMain;

import java.io.IOException;

// ~~~ THREADS ~~~
// launch() method of javafx.Application class internally calls start()
// after start() finishes, it executes the event-handler loop

// that is why we cannot run CommandLineMain.main() after stage.show() in start()
// CommandLineMain.main has a while-true loop which would prevent start() from ever finishing execution
// as a result, the event-handlers in launch() will never be executed
// so, CommandLineMain.main() and start() must be executed on different threads

// ~~~ OBSERVABLE LIST ~~~
// GUIMain -> ControllerManager.getInstance() -> FXMLLoaders -> Constructors for Controllers -> initialize() -> ObservableList synced with set
// But ControllerManager.getInstance() runs before commandLineMain() which adds items to the MenuManager
// So, the set and observableList in SetAdaptor of MenuManager are empty.
// So, right now, initialize() for the Controllers sets the ObservableLists to empty
// But immediately afterwards, GUIMain calls commandLineMain() which adds items to the MenuManager
// when commandLineMain() calls addItem() on MenuManager, the ObservableList is synced to the contents of the set

public class GuiMain extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        ControllerManager controllerManager = ControllerManager.getInstance();
        controllerManager.setStage(stage);
        controllerManager.setScene("navigation");

        stage.setTitle("Byte Me!");
        stage.getIcons().add( new Image(GuiMain.class.getResource("icon.jpg").toString() ));
        stage.show();

        Thread commandLineThread = new Thread( () -> {
            CommandLineMain.startCommandLine(controllerManager);
        } );

        commandLineThread.start();
    }

    public static void main(String[] args) {
        launch();
    }
}