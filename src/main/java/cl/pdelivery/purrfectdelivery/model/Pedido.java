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
            throw new IllegalArgumentException("Debe ingresar el nombre del cliente.");
        }
    }

    public void setDireccion(String direccion) {
        if (direccion != null && !direccion.isEmpty()) {
            this.direccion = direccion;
        } else {
            throw new IllegalArgumentException("Debe ingresar la dirección.");
        }
    }

    public void setCostoBase(double costoBase) {
        if (costoBase > 0) {
            this.costoBase = costoBase;
        } else {
            throw new IllegalArgumentException("El costo base debe ser mayor a 0.");
        }
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg > 0) {
            this.pesoKg = pesoKg;
        } else {
            throw new IllegalArgumentException("El peso debe ser mayor a 0.");
        }
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        if (fechaRegistro == null) {
            throw new IllegalArgumentException("Debe ingresar la fecha de registro");
        }

        if (!fechaRegistro.isAfter(LocalDate.now())) {
            this.fechaRegistro = fechaRegistro;
        } else {
            throw new IllegalArgumentException("La fecha de registro no puede ser posterior a la fecha actual.");
        }
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        if (this.fechaRegistro == null) {
            throw new IllegalArgumentException("Debe ingresar una fecha de registro primero.");
        }

        if (fechaEntrega == null) {
            throw new IllegalArgumentException("Debe ingresar la fecha de entrega.");
        }

        if (!fechaEntrega.isBefore(fechaRegistro)) {
            this.fechaEntrega = fechaEntrega;
        } else {
            throw new IllegalArgumentException("La fecha de entrega no puede ser antes de la fecha de registro.");
        }
    }

    public void setEstadoPedido(char estadoPedido) {
        if (estadoPedido == 'E' || estadoPedido == 'P' || estadoPedido == 'C' ||
                estadoPedido == 'e' || estadoPedido == 'p' || estadoPedido == 'c') {
            this.estadoPedido = estadoPedido;
        } else {
            throw new IllegalArgumentException("El Estado del pedido debe estar entre 'E', 'P' o 'C'.");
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
