package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public class EnvioProgramado extends Pedido{

    private char jornadaEntrega;
    private boolean requiereFirma;
    private double porcentajeDescuento;

    public EnvioProgramado(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, char jornadaEntrega, boolean requiereFirma, double porcentajeDescuento) {
        super(idPedido, nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        this.jornadaEntrega = jornadaEntrega;
        this.requiereFirma = requiereFirma;
        this.porcentajeDescuento = porcentajeDescuento;
    }


    // GETTER
    public char getJornadaEntrega() {
        return jornadaEntrega;
    }

    public boolean isRequiereFirma() {
        return requiereFirma;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
    // SETTER
    public void setJornadaEntrega(char jornadaEntrega) {
        if (this.jornadaEntrega == 'M' || this.jornadaEntrega == 'T' || this.jornadaEntrega == 'N' ||
            this.jornadaEntrega == 'm' || this.jornadaEntrega == 't' || this.jornadaEntrega == 'n'){
                this.jornadaEntrega = jornadaEntrega;
        } else {
            System.err.println("La jornada de entrega debe estar entre 'M', 'T' o 'N'.");
        }
    }

    public void setRequiereFirma(boolean requiereFirma) {
        this.requiereFirma = requiereFirma;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        if (this.porcentajeDescuento > 0){
            this.porcentajeDescuento = porcentajeDescuento;
        } else {
            System.err.println("El porcentaje de entrega debe ser mayor a 0.");
        }
    }

    // TO STRING
    @Override
    public String toString() {
        return super.toString() + "EnvioProgramado{" +
                "jornadaEntrega=" + jornadaEntrega +
                ", requiereFirma=" + requiereFirma +
                ", porcentajeDescuento=" + porcentajeDescuento +
                '}';
    }


    // METODOS
    @Override
    public double calcularTotal() {
        return 0;
    }

    @Override
    public double calcularCostoTotalIva() {
        return 0;
    }
}
