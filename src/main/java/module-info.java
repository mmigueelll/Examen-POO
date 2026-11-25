module cl.pdelivery.purrfectdelivery {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.pdelivery.purrfectdelivery to javafx.fxml;
    exports cl.pdelivery.purrfectdelivery;
}