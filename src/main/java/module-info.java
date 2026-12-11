module pasteleria {
    requires java.sql;
    requires javafx.base;
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    opens cl.duoc.pasteleria.app to javafx.fxml;
    opens cl.duoc.pasteleria.controller to javafx.fxml;
    opens cl.duoc.pasteleria.model to javafx.base;
    exports cl.duoc.pasteleria.app;
    exports cl.duoc.pasteleria.model;
}