package cl.pdelivery.purrfectdelivery.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class RegistroPedidoController {

    @FXML
    public Label labelDatosEnvioExpress;
    @FXML
    public Label labelTiempoTraslado;
    @FXML
    public CheckBox checkBoxPrioridadAlta;
    @FXML
    public Label labelRecargoUrgencia;
    @FXML
    public Label labelDatosEnvioProgramado;
    @FXML
    public Label labelJornadaEntrega;
    @FXML
    public CheckBox checkBoxRequiereFirma;
    @FXML
    public Label labelPorcentajeDescuento;
    @FXML
    public Label labelMensajeError;
    @FXML
    public ComboBox<Character> comboBoxEstadoEnvio;
    @FXML
    public ComboBox<String> comboBoxTipoEnvio;
    @FXML
    public ComboBox<Character> comboBoxJornadaEntrega;
    @FXML
    public DatePicker datePickerFechaEntrega;
    @FXML
    public DatePicker datePickerFechaRegistro;
    @FXML
    public TextField textFieldNombreCliente;
    @FXML
    public TextField textFieldDireccion;
    @FXML
    public TextField textFieldCostoBase;
    @FXML
    public TextField textFieldPesoKg;
    @FXML
    public TextField textFieldRecargoUrgencia;
    @FXML
    public TextField textFieldTiempoTraslado;
    @FXML
    public TextField textFieldPorcentajeDescuento;
    @FXML
    public Button buttonRegistrar;
    @FXML
    public Button buttonLimpiar;
    @FXML
    public Button buttonVolver;

    @FXML
    public void initialize(){

    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML
    protected void registrarPedido(){

    }

    @FXML
    protected void limpiar(){

    }

    @FXML
    protected void salirRegistro(){
        Stage stage = (Stage) buttonVolver.getScene().getWindow();
        stage.close();
    }

}
