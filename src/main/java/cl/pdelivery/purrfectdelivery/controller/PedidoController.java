package cl.pdelivery.purrfectdelivery.controller;

import cl.pdelivery.purrfectdelivery.model.Pedido;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PedidoController {

    @FXML
    public Pane paneEstadisticaSistema;
    @FXML
    public Label labelListaRegistrados;
    @FXML
    public Button buttonBuscar;
    @FXML
    public TextField textFieldBuscarID;
    @FXML
    public Label labelRegistrarEnvio;
    @FXML
    public Button buttonVentanaRegistro;
    @FXML
    public Button buttonEliminar;
    @FXML
    public Button buttonModificar;
    @FXML
    public Button buttonLimpiar;
    @FXML
    public TableColumn<Pedido, Double> tableColumnCostoTotal;
    @FXML
    public TableColumn<Pedido, Character> tableColumnEstado;
    @FXML
    public TableColumn<Pedido, String> tableColumnRutRepartidor;
    @FXML
    public TableColumn<Pedido, String> tableColumnNombreCliente;
    @FXML
    public TableColumn<Pedido, String> tableColumnTipo;
    @FXML
    public TableColumn<Pedido, Integer> tableColumnID;
    @FXML
    public TableView<Pedido> tableViewEnvio;
    @FXML
    public Label labelTitulo;
    @FXML
    public Label labelSubtitulo;


    public void modificarPedido() {
    }

    public void eliminarPedido() {
    }

    public void buscarPedido() {
    }

    public void limpiar() {
    }

    public void IrAregistrarPedido(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/cl/pdelivery/purrfectdelivery/pedido-view.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setOpacity(1);
            stage.setTitle("Ventana de Registro");
            stage.setScene(new Scene(root, 450, 450));
            stage.showAndWait();
        } catch (Exception ex){
            ex.getMessage();
        }
    }
}
