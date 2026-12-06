package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public abstract class Pedido implements CalcularIva{

    protected int idPedido;
    protected String nombreCliente;
    protected String direccion;
    protected double costoBase;
    protected double pesoKg;
    protected LocalDate fechaRegistro;
    protected LocalDate fechaEntrega;
    protected char estadoPedido;
    protected Repartidor repartidor;

    public Pedido(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor) {
        this.idPedido = idPedido;
        this.nombreCliente = nombreCliente;
        this.direccion = direccion;
        this.costoBase = costoBase;
        this.pesoKg = pesoKg;
        this.fechaRegistro = fechaRegistro;
        this.fechaEntrega = fechaEntrega;
        this.estadoPedido = estadoPedido;
        this.repartidor = repartidor;
    }

    // GETTER
    public int getIdPedido() {
        return idPedido;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public char getEstadoPedido() {
        return estadoPedido;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }


    //SETTER
    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public void setNombreCliente(String nombreCliente) {
        if (!this.nombreCliente.isEmpty()){
            this.nombreCliente = nombreCliente;
        } else {
            System.err.println("Debe ingresar el nombre del cliente.");
        }
    }

    public void setDireccion(String direccion) {
        if (!this.direccion.isEmpty()){
            this.direccion = direccion;
        } else {
            System.err.println("Debe ingresar la dirección.");
        }
    }

    public void setCostoBase(double costoBase) {
        if (this.costoBase > 0){
            this.costoBase = costoBase;
        } else {
            System.err.println("Debe ingresar el costo base.");
        }
    }

    public void setPesoKg(double pesoKg) {
        if (this.pesoKg > 0){
            this.pesoKg = pesoKg;
        } else {
            System.err.println("Debe ingresar el peso.");
        }
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        if (fechaRegistro == null){
            System.err.println("Debe ingresar la fecha de registro");
            return;
        }

        if (!fechaRegistro.isAfter(this.fechaEntrega)){
            this.fechaRegistro = fechaRegistro;
        } else {
            System.err.println("La fecha de registro no puede ser después de la feha de entrega.");
        }
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        if (this.fechaEntrega == null){
            System.err.println("Debe ingresar la fecha de entreda");
            return;
        }

        if (!fechaEntrega.isBefore(this.fechaRegistro)) {
            this.fechaEntrega = fechaEntrega;
        } else {
            System.err.println("La fecha de entrega no puede ser antes de la fecha de registro.");
        }
    }

    public void setEstadoPedido(char estadoPedido) {
        if (estadoPedido == 'E' || estadoPedido == 'P' || estadoPedido == 'C' ||
            estadoPedido == 'e' || estadoPedido == 'p' || estadoPedido == 'c')
        {
            this.estadoPedido = estadoPedido;
        } else {
            System.err.println("El Estado del pedido debe estar entre 'E', 'P' o 'C'.");
        }
    }

    public void setRepartidor(Repartidor repartidor) {
        this.repartidor = repartidor;
    }

    // TO STRING
    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", nombreCliente='" + nombreCliente + '\'' +
                ", direccion='" + direccion + '\'' +
                ", costoBase=" + costoBase +
                ", pesoKg=" + pesoKg +
                ", fechaRegistro=" + fechaRegistro +
                ", fechaEntrega=" + fechaEntrega +
                ", estadoPedido=" + estadoPedido +
                ", repartidor=" + repartidor +
                '}';
    }

    public abstract double calcularTotal();

}
