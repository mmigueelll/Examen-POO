package cl.pdelivery.purrfectdelivery.controller;

import cl.pdelivery.purrfectdelivery.model.EnvioExpress;
import cl.pdelivery.purrfectdelivery.model.EnvioProgramado;
import cl.pdelivery.purrfectdelivery.model.Pedido;
import cl.pdelivery.purrfectdelivery.model.Repartidor;
import cl.pdelivery.purrfectdelivery.repository.PedidoRepository;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.time.LocalDate;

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
    public ComboBox<String> comboBoxEstadoEnvio;
    @FXML
    public ComboBox<String> comboBoxTipoEnvio;
    @FXML
    public ComboBox<String> comboBoxJornadaEntrega;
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
    public ComboBox<String> comboBoxRepartidor;

    private ObservableList<Pedido> listaPedidos;

    public void recibirDatos(ObservableList<Pedido> listaPedidos){
        this.listaPedidos = listaPedidos;
    }

    @FXML
    public void initialize() throws SQLException {
        comboBoxTipoEnvio.getItems().addAll("Programado", "Express");
        comboBoxJornadaEntrega.getItems().addAll("Mañana", "Tarde", "Noche");
        comboBoxEstadoEnvio.getItems().addAll("Pendiente");
        comboBoxRepartidor.getItems().addAll(new PedidoRepository().obtenerRutRepartidores());

        comboBoxTipoEnvio.setOnAction( e -> {
            String tipo = comboBoxTipoEnvio.getValue();
            if (tipo == null){
                return;
            }
            if (tipo.equals("Programado")){
                labelDatosEnvioProgramado.setDisable(false);
                labelJornadaEntrega.setDisable(false);
                comboBoxJornadaEntrega.setDisable(false);
                checkBoxRequiereFirma.setDisable(false);
                labelPorcentajeDescuento.setDisable(false);
                textFieldPorcentajeDescuento.setDisable(false);

                labelDatosEnvioExpress.setDisable(true);
                labelTiempoTraslado.setDisable(true);
                textFieldTiempoTraslado.setDisable(true);
                checkBoxPrioridadAlta.setDisable(true);
                labelRecargoUrgencia.setDisable(true);
                textFieldRecargoUrgencia.setDisable(true);
            } else {
                labelDatosEnvioExpress.setDisable(false);
                labelTiempoTraslado.setDisable(false);
                textFieldTiempoTraslado.setDisable(false);
                checkBoxPrioridadAlta.setDisable(false);
                labelRecargoUrgencia.setDisable(false);
                textFieldRecargoUrgencia.setDisable(false);

                labelDatosEnvioProgramado.setDisable(true);
                labelJornadaEntrega.setDisable(true);
                comboBoxJornadaEntrega.setDisable(true);
                checkBoxRequiereFirma.setDisable(true);
                labelPorcentajeDescuento.setDisable(true);
                textFieldPorcentajeDescuento.setDisable(true);
            }
        });
    }

    @FXML
    protected void registrarPedido(){
        try {
            if (comboBoxTipoEnvio.getValue() == null) {
                labelMensajeError.setText("DEBE SELECCIONAR EL TIPO DE ENVÍO.");
                return;
            }
            if (comboBoxEstadoEnvio.getValue() == null) {
                labelMensajeError.setText("DEBE SELECCIONAR UN ESTADO DEL ENVÍO.");
                return;
            }

            if (comboBoxRepartidor.getValue() == null){
                labelMensajeError.setText("DEBE SELECCIONAR UN REPARTIDOR.");
                return;
            }

            Repartidor repartidorAsignado;
            Pedido p;

            String nombre = textFieldNombreCliente.getText();
            String direccion = textFieldDireccion.getText();
            double costoBase = Double.parseDouble(textFieldCostoBase.getText());
            double pesoKg = Double.parseDouble(textFieldPesoKg.getText());
            LocalDate fechaRegistro = datePickerFechaRegistro.getValue();
            LocalDate fechaEntrega = datePickerFechaEntrega.getValue();
            char estadoPedido = obtenerEstadoPedido();

            String rutRepartidor = comboBoxRepartidor.getValue();

            PedidoRepository r = new PedidoRepository();
            repartidorAsignado = r.buscarRepartidor(rutRepartidor);

            if (repartidorAsignado == null){
                labelMensajeError.setText("REPARTIDOR NO EXISTENTE.");
                return;
            }

            String tipo = comboBoxTipoEnvio.getValue();
            if (tipo.equals("Programado")) {
                if (comboBoxJornadaEntrega.getValue() == null){
                    labelMensajeError.setText("DEBE INGRESAR LA JORNADA DE ENTREGA.");
                    return;
                }

                char jornadaEntrega = obtenerJornadaEntrega();
                boolean requiereFirma = checkBoxRequiereFirma.isSelected();
                double porcDescuento = Double.parseDouble(textFieldPorcentajeDescuento.getText());

                p = new EnvioProgramado(
                        nombre,
                        direccion,
                        costoBase,
                        pesoKg,
                        fechaRegistro,
                        fechaEntrega,
                        estadoPedido,
                        repartidorAsignado,
                        jornadaEntrega,
                        requiereFirma,
                        porcDescuento
                );
            } else {
                double tiempoTraslado = Double.parseDouble(textFieldTiempoTraslado.getText());
                double recargoUrgencia = Double.parseDouble(textFieldRecargoUrgencia.getText());
                boolean prioridadAlta = checkBoxPrioridadAlta.isSelected();

                if (prioridadAlta && recargoUrgencia != 10000){
                    labelMensajeError.setText("EL RECARGO DEBE SER 10000 PESOS");
                    return;
                }

                p = new EnvioExpress(
                        nombre,
                        direccion,
                        costoBase,
                        pesoKg,
                        fechaRegistro,
                        fechaEntrega,
                        estadoPedido,
                        repartidorAsignado,
                        tiempoTraslado,
                        recargoUrgencia,
                        prioridadAlta
                );
            }

            if(p.getFechaRegistro().isBefore(LocalDate.now())){
                labelMensajeError.setText("LA FECHA DE REGISTRO NO DEBE SER ANTERIOR A LA FECHA ACTUAL");
                return;
            }

            boolean res = new PedidoRepository().registrarPedido(p);
            if (res){
                listaPedidos.add(p);
                mostrarMensaje("PEDIDO REGISTRADO");
                limpiar();
            } else {
                mostrarMensaje("PEDIDO NO REGISTRADO");
            }

        }catch (NumberFormatException ex) {
            labelMensajeError.setText("INGRESE VALORES NUMÉRICOS VÁLIDOS.");
        } catch (Exception ex) {
            labelMensajeError.setText( ex.getMessage() );
        }
    }

    @FXML
    protected void salirRegistro(){
        Stage stage = (Stage) buttonVolver.getScene().getWindow();
        stage.close();
    }

    public char obtenerEstadoPedido(){
        String seleccion = comboBoxEstadoEnvio.getValue();

        if(seleccion.equals("Pendiente")){
            return 'P';
        }

        if(seleccion.equals("Entregado")){
            return 'E';
        }

        if(seleccion.equals("Cancelado")) {
            return 'C';
        }
        return ' ';
    }

    public char obtenerJornadaEntrega(){
        String seleccion = comboBoxJornadaEntrega.getValue();

        if(seleccion.equals("Mañana")){
            return 'M';
        }

        if(seleccion.equals("Tarde")){
            return 'T';
        }

        if(seleccion.equals("Noche")) {
            return 'N';
        }
        return ' ';
    }

    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML
    protected void limpiar(){
        comboBoxTipoEnvio.setValue(null);
        comboBoxRepartidor.setValue(null);
        textFieldNombreCliente.setText("");
        textFieldDireccion.setText("");
        textFieldCostoBase.setText("");
        textFieldPesoKg.setText("");
        datePickerFechaRegistro.setValue(null);
        datePickerFechaEntrega.setValue(null);
        comboBoxEstadoEnvio.setValue(null);

        textFieldTiempoTraslado.setText("");
        checkBoxPrioridadAlta.setSelected(false);
        textFieldRecargoUrgencia.setText("");

        comboBoxJornadaEntrega.setValue(null);
        checkBoxRequiereFirma.setSelected(false);
        textFieldPorcentajeDescuento.setText("");

        labelDatosEnvioProgramado.setDisable(true);
        labelJornadaEntrega.setDisable(true);
        comboBoxJornadaEntrega.setDisable(true);
        checkBoxRequiereFirma.setDisable(true);
        labelPorcentajeDescuento.setDisable(true);
        textFieldPorcentajeDescuento.setDisable(true);

        labelDatosEnvioExpress.setDisable(true);
        labelTiempoTraslado.setDisable(true);
        textFieldTiempoTraslado.setDisable(true);
        checkBoxPrioridadAlta.setDisable(true);
        labelRecargoUrgencia.setDisable(true);
        textFieldRecargoUrgencia.setDisable(true);

        comboBoxTipoEnvio.setValue(null);
        textFieldNombreCliente.clear();
        textFieldDireccion.clear();
        textFieldCostoBase.clear();
        textFieldPesoKg.clear();
        datePickerFechaRegistro.setValue(null);
        datePickerFechaEntrega.setValue(null);
        comboBoxEstadoEnvio.setValue(null);
    }

}
