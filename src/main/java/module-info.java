module cl.pdelivery.purrfectdelivery {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    exports cl.pdelivery.purrfectdelivery;
    opens cl.pdelivery.purrfectdelivery to javafx.fxml;

    exports cl.pdelivery.purrfectdelivery.controller;
    opens cl.pdelivery.purrfectdelivery.controller to javafx.fxml;

    exports cl.pdelivery.purrfectdelivery.model;
    opens cl.pdelivery.purrfectdelivery.model to javafx.fxml;
}