package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public class EnvioExpress extends Pedido{

    private double tiempoTraslado;
    private double recargoUrgencia;
    private boolean prioridadAlta;

    public EnvioExpress(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, double tiempoTraslado, double recargoUrgencia, boolean prioridadAlta) {
        super(idPedido, nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        this.tiempoTraslado = tiempoTraslado;
        this.recargoUrgencia = recargoUrgencia;
        this.prioridadAlta = prioridadAlta;
    }

    // GETTER
    public double getTiempoTraslado() {
        return tiempoTraslado;
    }

    public double getRecargoUrgencia() {
        return recargoUrgencia;
    }

    public boolean isPrioridadAlta() {
        return prioridadAlta;
    }


    // SETTER
    public void setTiempoTraslado(double tiempoTraslado) {
        this.tiempoTraslado = tiempoTraslado;
    }

    public void setRecargoUrgencia(double recargoUrgencia) {
        this.recargoUrgencia = recargoUrgencia;
    }

    public void setPrioridadAlta(boolean prioridadAlta) {
        this.prioridadAlta = prioridadAlta;
    }


    // TO STRING
    @Override
    public String toString() {
        return super.toString() + "EnvioExpress{" +
                "tiempoTraslado=" + tiempoTraslado +
                ", recargoUrgencia=" + recargoUrgencia +
                ", prioridadAlta=" + prioridadAlta +
                '}';
    }


    // METODOS
    @Override
    public double calcularTotal() {
        return 0;
    }
}
