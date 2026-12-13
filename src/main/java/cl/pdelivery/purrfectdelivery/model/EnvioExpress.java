package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public class EnvioExpress extends Pedido{

    private double tiempoTraslado;
    private double recargoUrgencia;
    private boolean prioridadAlta;

    public EnvioExpress(String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, double tiempoTraslado, double recargoUrgencia, boolean prioridadAlta) {
        super(nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        setTiempoTraslado(tiempoTraslado);
        this.prioridadAlta = prioridadAlta;
        setRecargoUrgencia(recargoUrgencia);
    }

    public EnvioExpress(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, double tiempoTraslado, double recargoUrgencia, boolean prioridadAlta) {
        super(idPedido, nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        setTiempoTraslado(tiempoTraslado);
        this.prioridadAlta = prioridadAlta;
        setRecargoUrgencia(recargoUrgencia);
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
        if (tiempoTraslado > 0 && tiempoTraslado <= 720){
            this.tiempoTraslado = tiempoTraslado;
        } else {
            throw new IllegalArgumentException("EL TIEMPO DE TRASLADO DEBE ESTAR ENTRE 1 Y 720 MINUTOS.");
        }
    }

    public void setRecargoUrgencia(double recargoUrgencia) {
        if (prioridadAlta && recargoUrgencia != 10000){
            throw new IllegalArgumentException("EL RECARGO DEBE SER 10000 PESOS.");
        }

        if (recargoUrgencia < 5000 || recargoUrgencia > 10000) {
            throw new IllegalArgumentException("EL RECARGO DEBE ESTAR ENTRE 5000 Y 10000 PESOS.");
        }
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
        double costoTotal = super.costoBase + recargoUrgencia;

        return costoTotal;
    }

    @Override
    public String getTipo() {
        return "Express";
    }
}
