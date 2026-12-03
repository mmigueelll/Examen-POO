package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public abstract class Pedido {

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
        this.nombreCliente = nombreCliente;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public void setEstadoPedido(char estadoPedido) {
        this.estadoPedido = estadoPedido;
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
