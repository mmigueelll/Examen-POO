package cl.pdelivery.purrfectdelivery;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("pedido-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1120, 800);
        stage.setTitle("Sistema de gestión de envíos Purrrfect Delivery");
        stage.setScene(scene);
        stage.show();
    }
}
