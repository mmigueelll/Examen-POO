package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public class EnvioProgramado extends Pedido{

    private char jornadaEntrega;
    private boolean requiereUrgencia;
    boolean prioridadAlta;

    public EnvioProgramado(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, char jornadaEntrega, boolean requiereUrgencia, boolean prioridadAlta) {
        super(idPedido, nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        this.jornadaEntrega = jornadaEntrega;
        this.requiereUrgencia = requiereUrgencia;
        this.prioridadAlta = prioridadAlta;
    }


    // GETTER
    public char getJornadaEntrega() {
        return jornadaEntrega;
    }

    public boolean isRequiereUrgencia() {
        return requiereUrgencia;
    }

    public boolean isPrioridadAlta() {
        return prioridadAlta;
    }


    // SETTER
    public void setJornadaEntrega(char jornadaEntrega) {
        this.jornadaEntrega = jornadaEntrega;
    }

    public void setRequiereUrgencia(boolean requiereUrgencia) {
        this.requiereUrgencia = requiereUrgencia;
    }

    public void setPrioridadAlta(boolean prioridadAlta) {
        this.prioridadAlta = prioridadAlta;
    }


    // TO STRING
    @Override
    public String toString() {
        return super.toString() + "EnvioProgramado{" +
                "jornadaEntrega=" + jornadaEntrega +
                ", requiereUrgencia=" + requiereUrgencia +
                ", prioridadAlta=" + prioridadAlta +
                '}';
    }


    // METODOS
    @Override
    public double calcularTotal() {
        return 0;
    }
}
