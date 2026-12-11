package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public class EnvioExpress extends Pedido{

    private double tiempoTraslado;
    private double recargoUrgencia;
    private boolean prioridadAlta;

    public EnvioExpress(String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, double tiempoTraslado, double recargoUrgencia, boolean prioridadAlta) {
        super(nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        setTiempoTraslado(tiempoTraslado);
        setRecargoUrgencia(recargoUrgencia);
        this.prioridadAlta = prioridadAlta;
    }

    public EnvioExpress(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, double tiempoTraslado, double recargoUrgencia, boolean prioridadAlta) {
        super(idPedido, nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        setTiempoTraslado(tiempoTraslado);
        setRecargoUrgencia(recargoUrgencia);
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
        if (tiempoTraslado > 0){
            this.tiempoTraslado = tiempoTraslado;
        } else {
            throw new IllegalArgumentException("El tiempo de traslado debe ser mayor a 0.");
        }
    }

    public void setRecargoUrgencia(double recargoUrgencia) {
        if (recargoUrgencia >= 5000){
            this.recargoUrgencia = recargoUrgencia;
        } else {
            throw new IllegalArgumentException("El recargo debe ser mínimo 5000 pesos.");
        }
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
        double costoTotal = super.costoBase;

        if(prioridadAlta){
            costoTotal += recargoUrgencia;
        }

        return costoTotal;
    }

    @Override
    public String getTipo() {
        return "Express";
    }
}
