package cl.pdelivery.purrfectdelivery.controller;

import cl.pdelivery.purrfectdelivery.model.EnvioExpress;
import cl.pdelivery.purrfectdelivery.model.EnvioProgramado;
import cl.pdelivery.purrfectdelivery.model.Pedido;
import cl.pdelivery.purrfectdelivery.model.Repartidor;
import cl.pdelivery.purrfectdelivery.repository.PedidoRepository;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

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
    public ComboBox<String> comboBoxEstadoEnvio;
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
    public Label labelCostoTotal;
    @FXML
    public Label labelCantidadEnvios;
    @FXML
    public Label labelMensajeError;
    @FXML
    public ComboBox<String> comboBoxRepartidorAsignado;
    @FXML
    public Label labelIdEnvio;
    @FXML
    public Label labelTipoEnvio;
    @FXML
    public Label labelNombreCliente;
    @FXML
    public Label labelDireccion;
    @FXML
    public Label labelCostoBase;
    @FXML
    public Label labelPesoKg;
    @FXML
    public Label labelFechaRegistro;
    @FXML
    public Label labelFechaEntrega;
    @FXML
    public Label labelEstadoEnvio;
    @FXML
    public Label labelRepartidorAsignado;
    @FXML
    public Label labelCostoTotalEnvios;
    @FXML
    public Label labelTotalEnvios;
    @FXML
    public Label labelEstadisticasSistema;
    @FXML
    public Label labelMensajeGato;
    @FXML
    public Label labelId;
    @FXML
    public Label labelGatito;

    PedidoRepository pr = new PedidoRepository();

    private int numFrase = 0;

    @FXML
    public void initialize() throws SQLException {
        limpiar();
        comboBoxJornadaEntrega.getItems().addAll("Mañana", "Tarde", "Noche");
        comboBoxEstadoEnvio.getItems().addAll("Pendiente", "Entregado", "Cancelado");
        comboBoxRepartidorAsignado.getItems().addAll(pr.obtenerRutRepartidores());

        comboBoxTipoEnvio.getItems().addAll("Express","Programado");
        comboBoxTipoEnvio.setOnAction(event -> {
            String seleccion = comboBoxTipoEnvio.getValue();
            if (seleccion == null){
                return;
            }
            limpiarTipos();
            if(seleccion.equals("Express")){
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

        String[] frases = {
                "Purrrfect Delivery\nsiempre en marcha!",
                "Patitas a la obra...\n¡Hay envíos que revisar!",
                "Espero te encuentres bien hoy!\nMeow",
                "Revisando envíos con mucho\nestilo!",
                "El mejor sistema gestor de envíos!"
        };

        labelMensajeGato.setText(frases[0]);
        Timeline timer = new Timeline(new KeyFrame(Duration.seconds(8), event -> {
            numFrase = (numFrase + 1) % frases.length;
            labelMensajeGato.setText(frases[numFrase]);
        }));
        timer.setCycleCount(Animation.INDEFINITE);
        timer.play();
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

        ObservableList<Pedido> data = FXCollections.observableArrayList(pr.mostrarPedidos());
        tableViewEnvio.setItems(data);
        labelCantidadEnvios.setText(data.size()+"");

        for(Pedido p : tableViewEnvio.getItems()){
            costo += p.getCostoTotal();
        }

        labelCostoTotal.setText("$"+costo);

        }catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
        }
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
            cargarTabla();
        } catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
        }
    }

    @FXML
    protected void eliminarPedido() {
        try {

            int idPedido = Integer.parseInt(textFieldId.getText());

            if(mostrarAvisoEliminar(idPedido)){

                boolean resp = pr.eliminarPedido(idPedido);

                if(resp){
                    limpiar();
                    mostrarMensaje("ENVÍO ELIMINADO");
                }else{
                    mostrarMensaje("ENVÍO NO EXISTE");
                }
                return;
            }
            mostrarMensaje("NO SE ELIMINÓ EL ENVÍO");

        }catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
        }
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

            int id = Integer.parseInt(textFieldId.getText());
            String nombre = textFieldNombreCliente.getText();
            String direccion = textFieldDireccion.getText();
            double costoBase = Double.parseDouble(textFieldCostoBase.getText());
            double pesoKg = Double.parseDouble(textFieldPesoKg.getText());
            LocalDate fechaRegistro = datePickerFechaRegistro.getValue();
            LocalDate fechaEntrega = datePickerFechaEntrega.getValue();

            Pedido pedidoActual = pr.verPedido(id);
            if (pedidoActual == null){
                labelMensajeError.setText("EL ENVÍO NO EXISTE.");
                return;
            }
            char estadoPedido = obtenerEstadoPedido();
            pedidoActual.setEstadoPedido(estadoPedido);

            String rutRepartidor = comboBoxRepartidorAsignado.getValue();
            repartidorAsignado = pr.buscarRepartidor(rutRepartidor);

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

                if (prioridadAlta && recargoUrgencia != 10000){
                    labelMensajeError.setText("EL RECARGO DEBE SER 10000 PESOS");
                    return;
                }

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
                mostrarMensaje("ENVÍO MODIFICADO");
            } else {
                mostrarMensaje("ENVÍO NO MODIFICADO");
            }

        }catch (NumberFormatException ex) {
            labelMensajeError.setText("INGRESE VALORES NUMÉRICOS VÁLIDOS.");
        } catch (Exception ex) {
            labelMensajeError.setText(ex.getMessage());
        }
    }

    @FXML
    protected void buscarPedido() {
        try {

            if(textFieldBuscarID.getText().isBlank()){
                labelMensajeError.setText("DEBE INGRESAR UN ID PARA BUSCAR");
                return;
            }

            int idPedido = Integer.parseInt(textFieldBuscarID.getText());

            Pedido p = pr.verPedido(idPedido);

            if(p == null){
                labelMensajeError.setText("NO SE ENCONTRÓ ENVÍO CON EL ID: "+idPedido);
                return;
            }
            labelMensajeError.setText("ENVÍO ENCONTRADO");

            textFieldId.setText(textFieldBuscarID.getText());
            comboBoxTipoEnvio.setValue(p.getTipo());
            comboBoxRepartidorAsignado.setValue(p.getRutRepartidor());
            textFieldNombreCliente.setText(p.getNombreCliente());
            textFieldDireccion.setText(p.getDireccion());
            textFieldCostoBase.setText(p.getCostoBase()+"");
            textFieldPesoKg.setText(p.getPesoKg()+"");
            datePickerFechaRegistro.setValue(p.getFechaRegistro());
            datePickerFechaEntrega.setValue(p.getFechaEntrega());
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

            activarFormulario();

            if(p.getEstadoPedido() == 'C'){
                comboBoxEstadoEnvio.setDisable(true);
                buttonModificar.setDisable(true);
                buttonEliminar.setDisable(true);
                labelMensajeError.setText("ESTE ENVÍO ESTÁ CANCELADO, NO SE PUEDE ELIMINAR NI MODIFICAR");
            }

        }catch (NumberFormatException ex){
            labelMensajeError.setText("DEBE INGRESAR NÚMEROS EN LOS CAMPOS NÚMERICOS");
        }catch (Exception ex){
            labelMensajeError.setText(ex.getMessage());
        }
    }


    public void mostrarMensaje(String mensaje){
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("AVISO");
        alerta.setHeaderText("INFORMACIÓN");
        alerta.setContentText(mensaje);
        alerta.show();
    }

    public boolean mostrarAvisoEliminar(int idPedido){
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmación de eliminación de Envío");
        alerta.setHeaderText("¿Desea eliminar el Envío N°"+idPedido+"?");
        alerta.setContentText("Esta acción borrará el registro del envío de forma permanente.");
        Optional<ButtonType> respuesta = alerta.showAndWait();
        return respuesta.isPresent() && respuesta.get() == ButtonType.OK;
    }

    public char obtenerEstadoPedido(){
        String seleccion = comboBoxEstadoEnvio.getValue();

        if(seleccion.equals("Pendiente")){
            return 'P';
        }else if(seleccion.equals("Entregado")){
            return 'E';
        }
        return 'C';
    }

    public char obtenerJornadaEntrega(){
        String seleccion = comboBoxJornadaEntrega.getValue();

        if(seleccion.equals("Mañana")){
            return 'M';
        }else if(seleccion.equals("Tarde")){
            return 'T';
        }
        return 'N';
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

    public void desactivarFormulario(){
        labelTipoEnvio.setDisable(true);
        labelIdEnvio.setDisable(true);
        labelRepartidorAsignado.setDisable(true);
        labelNombreCliente.setDisable(true);
        labelDireccion.setDisable(true);
        labelCostoBase.setDisable(true);
        labelPesoKg.setDisable(true);
        labelFechaRegistro.setDisable(true);
        labelFechaEntrega.setDisable(true);
        labelEstadoEnvio.setDisable(true);
        textFieldId.setDisable(true);
        comboBoxTipoEnvio.setDisable(true);
        comboBoxRepartidorAsignado.setDisable(true);
        textFieldNombreCliente.setDisable(true);
        textFieldDireccion.setDisable(true);
        textFieldCostoBase.setDisable(true);
        textFieldPesoKg.setDisable(true);
        datePickerFechaRegistro.setDisable(true);
        datePickerFechaEntrega.setDisable(true);
        comboBoxEstadoEnvio.setDisable(true);
        buttonLimpiar.setDisable(true);
    }

    public void activarFormulario(){
        labelTipoEnvio.setDisable(false);
        labelIdEnvio.setDisable(false);
        labelRepartidorAsignado.setDisable(false);
        labelNombreCliente.setDisable(false);
        labelDireccion.setDisable(false);
        labelCostoBase.setDisable(false);
        labelPesoKg.setDisable(false);
        labelFechaRegistro.setDisable(false);
        labelFechaEntrega.setDisable(false);
        labelEstadoEnvio.setDisable(false);
        textFieldId.setDisable(false);
        comboBoxTipoEnvio.setDisable(false);
        comboBoxRepartidorAsignado.setDisable(false);
        textFieldNombreCliente.setDisable(false);
        textFieldDireccion.setDisable(false);
        textFieldCostoBase.setDisable(false);
        textFieldPesoKg.setDisable(false);
        datePickerFechaRegistro.setDisable(false);
        datePickerFechaEntrega.setDisable(false);
        comboBoxEstadoEnvio.setDisable(false);
        buttonModificar.setDisable(false);
        buttonEliminar.setDisable(false);
        buttonLimpiar.setDisable(false);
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
        textFieldBuscarID.clear();
        datePickerFechaRegistro.setValue(null);
        datePickerFechaEntrega.setValue(null);
        comboBoxEstadoEnvio.setValue(null);
        buttonModificar.setDisable(true);
        buttonEliminar.setDisable(true);
        labelMensajeError.setText("");
        limpiarTipos();
        desactivarFormulario();
        cargarTabla();
    }
}
