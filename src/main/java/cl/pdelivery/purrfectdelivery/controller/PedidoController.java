package cl.pdelivery.purrfectdelivery.controller;

import cl.pdelivery.purrfectdelivery.model.Pedido;
import cl.pdelivery.purrfectdelivery.repository.PedidoRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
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
    @FXML
    public TextField textFieldId;
    @FXML
    public ComboBox<String> comboBoxTipoEnvio;
    @FXML
    public TextField textFieldNombreCliente;
    @FXML
    public TextField textFieldDireccion;
    @FXML
    public TextField textFieldCostoBase;
    @FXML
    public TextField textFieldPesoKg;
    @FXML
    public DatePicker datePickerFechaRegistro;
    @FXML
    public DatePicker datePickerFechaEntrega;
    @FXML
    public ComboBox<Character> comboBoxEstadoEnvio; // PUEDE MOSTRAR EL NOMBRE ENTERO PERO SIGUE SIENDO CHAR
    @FXML
    public Label labelTiempoTraslado;
    @FXML
    public TextField textFieldTiempoTraslado;
    @FXML
    public Label labelRecargoUrgencia;
    @FXML
    public CheckBox checkBoxPrioridadAlta;
    @FXML
    public TextField textFieldRecargoUrgencia;
    @FXML
    public Label labelJornadaEntrega;
    @FXML
    public ComboBox<Character> comboBoxJornadaEntrega;
    @FXML
    public CheckBox checkBoxRequiereFirma;
    @FXML
    public Label labelPorcentajeDescuento;
    @FXML
    public TextField textFieldPorcentajeDescuento;
    @FXML
    public Label labelCostoTotal; // se debe actualizar como si fuera acumulador y poniendole $ delante para más bonito
    @FXML
    public Label labelCantidadEnvios; // se debe actualizar según num envios
    @FXML
    public Label labelMensajeError;
    @FXML
    public ComboBox<String> comboBoxRepartidorAsignado;

    PedidoRepository pr = new PedidoRepository();

    @FXML
    public void initialize(){
        cargarTabla();
        comboBoxJornadaEntrega.getItems().addAll('M', 'T', 'N');

        comboBoxEstadoEnvio.getItems().addAll('P', 'E', 'C');


        comboBoxTipoEnvio.getItems().addAll("Express","Programado");
        comboBoxTipoEnvio.setOnAction(event -> {
            String seleccion = comboBoxTipoEnvio.getValue();
            limpiarTipos();
            if("Express".equals(seleccion)){
                labelTiempoTraslado.setDisable(false);
                labelRecargoUrgencia.setDisable(false);
                textFieldTiempoTraslado.setDisable(false);
                textFieldRecargoUrgencia.setDisable(false);
                checkBoxPrioridadAlta.setDisable(false);

            }else{

                labelJornadaEntrega.setDisable(false);
                labelPorcentajeDescuento.setDisable(false);
                comboBoxJornadaEntrega.setDisable(false);
                textFieldPorcentajeDescuento.setDisable(false);
                textFieldPorcentajeDescuento.clear();
                checkBoxRequiereFirma.setDisable(false);

            }
        });

    }

    public void cargarTabla(){
        try {

        tableColumnID.setCellValueFactory(new PropertyValueFactory<>("idPedido"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnNombreCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        tableColumnRutRepartidor.setCellValueFactory(new PropertyValueFactory<>("rutRepartidor"));
        tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estadoPedido"));
        tableColumnCostoTotal.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));

        ObservableList<Pedido> data = FXCollections.observableArrayList(pr.mostrarPedidos());
        tableViewEnvio.setItems(data);

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }
    }

    public void limpiarTipos(){
        labelTiempoTraslado.setDisable(true);
        labelRecargoUrgencia.setDisable(true);
        textFieldTiempoTraslado.setDisable(true);
        textFieldTiempoTraslado.clear();
        textFieldRecargoUrgencia.setDisable(true);
        textFieldRecargoUrgencia.clear();
        checkBoxPrioridadAlta.setDisable(true);
        checkBoxPrioridadAlta.setSelected(false);

        labelJornadaEntrega.setDisable(true);
        labelPorcentajeDescuento.setDisable(true);
        comboBoxJornadaEntrega.setDisable(true);
        comboBoxJornadaEntrega.setValue(null);
        textFieldPorcentajeDescuento.setDisable(true);
        textFieldPorcentajeDescuento.clear();
        checkBoxRequiereFirma.setDisable(true);
        checkBoxRequiereFirma.setSelected(false);

    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML
    protected void modificarPedido() {

    }

    @FXML
    protected void eliminarPedido() {

    }

    @FXML
    protected void buscarPedido() {

        buttonModificar.setDisable(false);
        buttonEliminar.setDisable(false);

    }

    @FXML
    protected void limpiar() {
        textFieldId.clear();
        comboBoxTipoEnvio.setValue(null);
        comboBoxRepartidorAsignado.setValue(null);
        textFieldNombreCliente.clear();
        textFieldDireccion.clear();
        textFieldCostoBase.clear();
        textFieldPesoKg.clear();
        datePickerFechaRegistro.setValue(null);
        datePickerFechaEntrega.setValue(null);
        comboBoxEstadoEnvio.setValue(null);
        buttonModificar.setDisable(true);
        buttonEliminar.setDisable(true);
        limpiarTipos();

    }

    @FXML
    public void IrAregistrarPedido() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/cl/pdelivery/purrfectdelivery/registro-pedido-view.fxml"));
            Parent root = fxmlLoader.load();

            RegistroPedidoController registroController = fxmlLoader.getController();
            ObservableList<Pedido> listaPedidos = FXCollections.observableList(pr.mostrarPedidos());
            registroController.recibirDatos(listaPedidos);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Ventana de Registro");
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (Exception ex){
            System.err.println(ex.getMessage());
        }
    }
}
