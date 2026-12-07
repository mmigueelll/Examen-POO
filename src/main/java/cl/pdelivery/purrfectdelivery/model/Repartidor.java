package cl.pdelivery.purrfectdelivery.model;

public class Repartidor {

    private String rutRepartidor;
    private String nombreRepartidor;
    private int telefono;
    private String patenteVehiculo;

    public Repartidor(String rutRepartidor, String nombreRepartidor, int telefono, String patenteVehiculo) {
        this.rutRepartidor = rutRepartidor;
        this.nombreRepartidor = nombreRepartidor;
        this.telefono = telefono;
        this.patenteVehiculo = patenteVehiculo;
    }


    // GETTER
    public String getRutRepartidor() {
        return rutRepartidor;
    }

    public String getnombreRepartidor() {
        return nombreRepartidor;
    }

    public int getTelefono() {
        return telefono;
    }

    public String getPatenteVehiculo() {
        return patenteVehiculo;
    }


    // SETTER
    public void setRutRepartidor(String rutRepartidor) {
        this.rutRepartidor = rutRepartidor;
    }

    public void setNombreRepartidor(String nombreRepartidor) {
        this.nombreRepartidor = nombreRepartidor;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public void setPatenteVehiculo(String patenteVehiculo) {
        this.patenteVehiculo = patenteVehiculo;
    }


    // TO STRING
    @Override
    public String toString() {
        return "Repartidor{" +
                "rutRepartidor='" + rutRepartidor + '\'' +
                ", nombreRepartidor='" + nombreRepartidor + '\'' +
                ", telefono=" + telefono +
                ", patenteVehiculo='" + patenteVehiculo + '\'' +
                '}';
    }
}
