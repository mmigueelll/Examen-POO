package cl.pdelivery.purrfectdelivery.controller;

import cl.pdelivery.purrfectdelivery.model.Pedido;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;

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
}
