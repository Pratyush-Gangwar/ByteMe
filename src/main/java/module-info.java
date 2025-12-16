module com.iiitd {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.iiitd to javafx.fxml;
    exports com.iiitd;
    exports com.iiitd.controllers;
    exports logic;
    exports domain.users;
    exports domain.menu;
    exports domain.orders;
    exports ui;
    exports ui.customer;
    opens com.iiitd.controllers to javafx.fxml;
}