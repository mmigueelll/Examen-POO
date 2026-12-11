package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public class EnvioProgramado extends Pedido{

    private char jornadaEntrega;
    private boolean requiereFirma;
    private double porcentajeDescuento;

    public EnvioProgramado(String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, char jornadaEntrega, boolean requiereFirma, double porcentajeDescuento) {
        super(nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        setJornadaEntrega(jornadaEntrega);
        this.requiereFirma = requiereFirma;
        setPorcentajeDescuento(porcentajeDescuento);
    }

    public EnvioProgramado(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor, char jornadaEntrega, boolean requiereFirma, double porcentajeDescuento) {
        super(idPedido, nombreCliente, direccion, costoBase, pesoKg, fechaRegistro, fechaEntrega, estadoPedido, repartidor);
        setJornadaEntrega(jornadaEntrega);
        this.requiereFirma = requiereFirma;
        setPorcentajeDescuento(porcentajeDescuento);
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
        if (jornadaEntrega == 'M' || jornadaEntrega == 'T' || jornadaEntrega == 'N' ||
            jornadaEntrega == 'm' || jornadaEntrega == 't' || jornadaEntrega == 'n'){
                this.jornadaEntrega = jornadaEntrega;
        } else {
            throw new IllegalArgumentException("LA JORNADA DE ENTREGA DEBE ESTAR ENTRE 'M', 'T' o 'N'.");
        }
    }

    public void setRequiereFirma(boolean requiereFirma) {
        this.requiereFirma = requiereFirma;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        if (porcentajeDescuento >= 0 && porcentajeDescuento <= 100){
            this.porcentajeDescuento = porcentajeDescuento;
        } else {
            throw new IllegalArgumentException("EL PORCENTAJE DE DESCUENTO DEBE ESTAR ENTRE 0 Y 100.");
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
        double costoTotal = super.costoBase - (super.costoBase * (porcentajeDescuento/100));

        return costoTotal;
    }

    @Override
    public String getTipo() {
        return "Programado";
    }

    public String getJornada(){
        String mensaje = "";

        if(this.jornadaEntrega == 'M'){
            mensaje = "Mañana";
        }

        if(this.jornadaEntrega == 'T'){
            mensaje = "Tarde";
        }

        if(this.jornadaEntrega == 'N'){
            mensaje = "Noche";
        }

        return mensaje;
    }
}
