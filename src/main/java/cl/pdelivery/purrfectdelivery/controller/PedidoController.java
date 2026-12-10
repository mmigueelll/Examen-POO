package cl.pdelivery.purrfectdelivery.controller;

import cl.pdelivery.purrfectdelivery.model.EnvioExpress;
import cl.pdelivery.purrfectdelivery.model.EnvioProgramado;
import cl.pdelivery.purrfectdelivery.model.Pedido;
import cl.pdelivery.purrfectdelivery.model.Repartidor;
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

import java.sql.SQLException;
import java.time.LocalDate;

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
    public ComboBox<String> comboBoxEstadoEnvio; // PUEDE MOSTRAR EL NOMBRE ENTERO PERO SIGUE SIENDO CHAR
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
    public ComboBox<String> comboBoxJornadaEntrega;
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
    private ObservableList<Pedido> listaPedidos;

    {
        try {
            listaPedidos = FXCollections.observableArrayList(new PedidoRepository().mostrarPedidos());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void initialize() throws SQLException {
        cargarTabla();
        comboBoxJornadaEntrega.getItems().addAll("Mañana", "Tarde", "Noche");
        comboBoxEstadoEnvio.getItems().addAll("Pendiente", "Entregado", "Cancelado");
        comboBoxRepartidorAsignado.getItems().addAll(new PedidoRepository().obtenerRutRepartidores());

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
        double costo = 0;
        try {

        tableColumnID.setCellValueFactory(new PropertyValueFactory<>("idPedido"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnNombreCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        tableColumnRutRepartidor.setCellValueFactory(new PropertyValueFactory<>("rutRepartidor"));
        tableColumnEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tableColumnCostoTotal.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));

        tableViewEnvio.setItems(listaPedidos);

        for(Pedido p : tableViewEnvio.getItems()){
            costo += p.getCostoTotal();
        }

        labelCostoTotal.setText("$"+costo);
        labelCantidadEnvios.setText(listaPedidos.size()+"");

        }catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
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
        try {
            if (comboBoxTipoEnvio.getValue() == null) {
                labelMensajeError.setText("DEBE SELECCIONAR EL TIPO DE ENVÍO.");
                return;
            }
            if (comboBoxEstadoEnvio.getValue() == null) {
                labelMensajeError.setText("DEBE SELECCIONAR UN ESTADO DEL ENVÍO.");
                return;
            }

            if (comboBoxRepartidorAsignado.getValue() == null){
                labelMensajeError.setText("DEBE SELECCIONAR UN REPARTIDOR.");
                return;
            }

            Repartidor repartidorAsignado;
            Pedido p;

            int id = Integer.parseInt(textFieldBuscarID.getText());
            String nombre = textFieldNombreCliente.getText();
            String direccion = textFieldDireccion.getText();
            double costoBase = Double.parseDouble(textFieldCostoBase.getText());
            double pesoKg = Double.parseDouble(textFieldPesoKg.getText());
            LocalDate fechaRegistro = datePickerFechaRegistro.getValue();
            LocalDate fechaEntrega = datePickerFechaEntrega.getValue();
            char estadoPedido = obtenerEstadoPedido();

            String rutRepartidor = comboBoxRepartidorAsignado.getValue();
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
                        id,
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

                p = new EnvioExpress(
                        id,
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

            boolean resp = pr.modificarPedido(p);
            if (resp){
                limpiar();
                cargarTabla();
                mostrarMensaje("PEDIDO MODIFICADO");
            } else {
                mostrarMensaje("PEDIDO NO MODIFICADO");
            }

        }catch (NumberFormatException ex) {
            labelMensajeError.setText("INGRESE VALORES NUMÉRICOS VÁLIDOS.");
        } catch (Exception ex) {
            labelMensajeError.setText(ex.getMessage());
        }
    }

    @FXML
    protected void eliminarPedido() {
        try {

            int idPedido = Integer.parseInt(textFieldId.getText());

            boolean resp = pr.eliminarPedido(idPedido);

            if(resp){
                limpiar();
                cargarTabla();
                mostrarMensaje("PEDIDO ELIMINADO");
            }else{
                mostrarMensaje("PEDIDO NO EXISTE");
            }

        }catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
        }
    }

    @FXML
    protected void buscarPedido() {
        try {

            int idPedido = Integer.parseInt(textFieldBuscarID.getText());

            Pedido p = pr.verPedido(idPedido);

            if(p == null){
                labelMensajeError.setText("DEBE INGRESAR UN ID PARA BUSCAR");
                return;
            }

            textFieldId.setText(textFieldBuscarID.getText());
            comboBoxTipoEnvio.setValue(p.getTipo());
            comboBoxRepartidorAsignado.setValue(p.getRutRepartidor());
            textFieldNombreCliente.setText(p.getNombreCliente());
            textFieldDireccion.setText(p.getDireccion());
            textFieldCostoBase.setText(p.getCostoBase()+"");
            textFieldPesoKg.setText(p.getPesoKg()+"");
            datePickerFechaRegistro.setValue(p.getFechaRegistro());
            datePickerFechaEntrega.setValue(p.getFechaRegistro());
            comboBoxEstadoEnvio.setValue(p.getEstado());

            if(p instanceof EnvioExpress exp){
                textFieldTiempoTraslado.setText(exp.getTiempoTraslado()+"");
                checkBoxPrioridadAlta.setSelected(exp.isPrioridadAlta());
                textFieldRecargoUrgencia.setText(exp.getRecargoUrgencia()+"");

            }else if (p instanceof EnvioProgramado pro){
                comboBoxJornadaEntrega.setValue(pro.getJornada());
                checkBoxRequiereFirma.setSelected(pro.isRequiereFirma());
                textFieldPorcentajeDescuento.setText(pro.getPorcentajeDescuento()+"");

            }

            buttonModificar.setDisable(false);
            buttonEliminar.setDisable(false);
            datePickerFechaRegistro.setDisable(true);

        }catch (NumberFormatException ex){
            labelMensajeError.setText("Debe ingresar números en los campos númericos");
        }catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
        }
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

        datePickerFechaRegistro.setDisable(false);

    }

    @FXML
    public void IrAregistrarPedido() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/cl/pdelivery/purrfectdelivery/registro-pedido-view.fxml"));
            Parent root = fxmlLoader.load();

            RegistroPedidoController registroController = fxmlLoader.getController();
            registroController.recibirDatos(tableViewEnvio.getItems());

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Ventana de Registro");
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
        }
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
}
