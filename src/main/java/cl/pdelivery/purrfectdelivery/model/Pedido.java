package cl.pdelivery.purrfectdelivery.model;

import java.time.LocalDate;

public abstract class Pedido implements CalcularIva {

    protected int idPedido;
    protected String nombreCliente;
    protected String direccion;
    protected double costoBase;
    protected double pesoKg;
    protected LocalDate fechaRegistro;
    protected LocalDate fechaEntrega;
    protected char estadoPedido;
    protected Repartidor repartidor;

    public Pedido(String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor) {
        setNombreCliente(nombreCliente);
        setDireccion(direccion);
        setCostoBase(costoBase);
        setPesoKg(pesoKg);
        setFechaRegistro(fechaRegistro);
        setFechaEntrega(fechaEntrega);
        setEstadoPedido(estadoPedido);
        this.repartidor = repartidor;
    }

    public Pedido(int idPedido, String nombreCliente, String direccion, double costoBase, double pesoKg, LocalDate fechaRegistro, LocalDate fechaEntrega, char estadoPedido, Repartidor repartidor) {
        this.idPedido = idPedido;
        setNombreCliente(nombreCliente);
        setDireccion(direccion);
        setCostoBase(costoBase);
        setPesoKg(pesoKg);
        setFechaRegistro(fechaRegistro);
        setFechaEntrega(fechaEntrega);
        setEstadoPedido(estadoPedido);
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
        if (nombreCliente != null && !nombreCliente.isEmpty()) {
            this.nombreCliente = nombreCliente;
        } else {
            throw new IllegalArgumentException("DEBE INGRESAR EL NOMBRE DEL CLIENTE.");
        }
    }

    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.isEmpty()) {
            this.direccion = direccion;
        } else {
            throw new IllegalArgumentException("DEBE INGRESAR LA DIRECCION.");
        }
    }

    public void setCostoBase(double costoBase) {
        if (costoBase > 0) {
            this.costoBase = costoBase;
        } else {
            throw new IllegalArgumentException("EL COSTO BASE DEBE SER MAYOR A 0.");
        }
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg > 0) {
            this.pesoKg = pesoKg;
        } else {
            throw new IllegalArgumentException("EL PESO (KG) DEBE DER MAYOR A 0.");
        }
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        if (fechaRegistro == null) {
            throw new IllegalArgumentException("DEBE INGRESAR LA FECHA DE REGISTRO.");
        }

        if (!fechaRegistro.isAfter(LocalDate.now())) {
            this.fechaRegistro = fechaRegistro;
        } else {
            throw new IllegalArgumentException("LA FECHA DE REGISTRO NO PUEDE SER POSTERIOR A LA FECHA ACTUAL.");
        }
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        if (this.fechaRegistro == null) {
            throw new IllegalArgumentException("DEBE INGRESAR UNA FECHA DE REGISTRO PRIMERO.");
        }

        if (fechaEntrega == null) {
            throw new IllegalArgumentException("DEBE INGRESAR LA FECHA DE ENTREGA.");
        }

        if (!fechaEntrega.isBefore(fechaRegistro)) {
            this.fechaEntrega = fechaEntrega;
        } else {
            throw new IllegalArgumentException("LA FECHA DE ENTREGA NO PUEDE SER ANTERIOR A LA FECHA DE REGISTRO.");
        }
    }

    public void setEstadoPedido(char estadoPedido) {
        estadoPedido = Character.toUpperCase(estadoPedido);

        if (estadoPedido != 'P' && estadoPedido != 'E' && estadoPedido != 'C') {
            throw new IllegalArgumentException("ESTADO INVÁLIDO.");
        }

        if (this.estadoPedido == estadoPedido) {
            return;
        }

        if (this.estadoPedido == 'P' && estadoPedido != 'E') {
            throw new IllegalArgumentException("UN PEDIDO PENDIENTE SOLO PUEDE CAMBIAR A ENTREGADO.");
        }
        if (this.estadoPedido == 'E' && estadoPedido != 'C') {
            throw new IllegalArgumentException("UN PEDIDO ENTREGADO SOLO PUEDE CAMBIAR A CANCELADO.");
        }
        if (this.estadoPedido == 'C') {
            throw new IllegalArgumentException("UN PEDIDO CANCELADO NO PUEDE CAMBIAR DE ESTADO.");
        }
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

    public abstract String getTipo();

    @Override
    public double calcularCostoTotalIva() {
        double costoTotalIva = calcularTotal() + (calcularTotal() * IVA);

        return costoTotalIva;
    }

    public double getCostoTotal() {
        return Math.round(calcularCostoTotalIva());
    }

    public String getRutRepartidor() {
        return this.repartidor.getRutRepartidor();
    }

    public String getEstado(){
        String mensaje = "";

        if(this.estadoPedido == 'P'){
            mensaje = "Pendiente";
        }

        if(this.estadoPedido == 'E'){
            mensaje = "Entregado";
        }

        if(this.estadoPedido == 'C'){
            mensaje = "Cancelado";
        }

        return mensaje;
    }
}
