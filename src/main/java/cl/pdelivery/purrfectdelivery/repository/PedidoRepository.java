package cl.pdelivery.purrfectdelivery.repository;

import cl.pdelivery.purrfectdelivery.model.EnvioExpress;
import cl.pdelivery.purrfectdelivery.model.EnvioProgramado;
import cl.pdelivery.purrfectdelivery.model.Pedido;
import cl.pdelivery.purrfectdelivery.model.Repartidor;
import cl.pdelivery.purrfectdelivery.utils.Conexion;
import javafx.collections.ObservableList;

import java.lang.reflect.Type;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class PedidoRepository {
    private Connection coneLocal;

    public PedidoRepository() {
    }

    public boolean registrarPedido(Pedido p) throws SQLException {
        boolean resp = false;

        try {
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO envio VALUES(NULL,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ps.setString(2, p.getNombreCliente());
            ps.setString(3, p.getDireccion());
            ps.setDouble(4, p.getCostoBase());
            ps.setDouble(5, p.getPesoKg());
            ps.setDate(6, Date.valueOf(p.getFechaRegistro()));
            ps.setDate(7, Date.valueOf(p.getFechaEntrega()));
            ps.setString(8, String.valueOf(p.getEstadoPedido()));
            ps.setString(9, p.getRepartidor().getRutRepartidor());

            if (p instanceof EnvioExpress e){
                ps.setString(1, "Express");

                ps.setDouble(10, e.getTiempoTraslado());
                ps.setDouble(11, e.getRecargoUrgencia());
                ps.setBoolean(12, e.isPrioridadAlta());

                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.BOOLEAN);
                ps.setNull(15, Types.DOUBLE);
            } else if (p instanceof EnvioProgramado ep) {
                ps.setString(1, "Programado");

                ps.setNull(10, Types.DOUBLE);
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.BOOLEAN);

                ps.setString(13, String.valueOf(ep.getJornadaEntrega()));
                ps.setBoolean(14, ep.isRequiereFirma());
                ps.setDouble(15, ep.getPorcentajeDescuento());
            }

            int i = ps.executeUpdate();
            if (i == 1){
                resp = true;
            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public ArrayList<Pedido> mostrarPedidos() throws SQLException {
        ArrayList<Pedido> pedidos = new ArrayList<>();

        try {
            coneLocal = new Conexion().getCone();

            String sql = "SELECT * FROM envio";

            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Pedido p;

                int idPedido = rs.getInt(1);
                String tipoEnvio = rs.getString(2);
                String nombreCliente = rs.getString(3);
                String direccion = rs.getString(4);
                double costoBase = rs.getDouble(5);
                double pesoKg = rs.getDouble(6);
                LocalDate fechaRegistro = rs.getDate(7).toLocalDate();
                LocalDate fechaEntrega = rs.getDate(8).toLocalDate();
                char estadoPedido = rs.getString(9).charAt(0);
                String rutRepartidor = rs.getString(10);

                Repartidor repartidorEncontrado = buscarRepartidor(rutRepartidor);

                if(tipoEnvio.equals("Express")){
                    double tiempoTraslado = rs.getDouble(11);
                    double recargoUrgencia = rs.getDouble(12);
                    boolean prioridadAlta = rs.getBoolean(13);

                    p = new EnvioExpress(idPedido,nombreCliente,direccion,costoBase,pesoKg,fechaRegistro,fechaEntrega,estadoPedido,repartidorEncontrado,tiempoTraslado,recargoUrgencia,prioridadAlta);

                }else{

                    char jornadaEntrega = rs.getString(14).charAt(0);
                    boolean requiereFirma = rs.getBoolean(15);
                    double porcentajeDescuento = rs.getDouble(16);

                    p = new EnvioProgramado(idPedido,nombreCliente,direccion,costoBase,pesoKg,fechaRegistro,fechaEntrega,estadoPedido,repartidorEncontrado,jornadaEntrega,requiereFirma,porcentajeDescuento);

                }
                pedidos.add(p);
            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return pedidos;
    }

    public Pedido verPedido(int idBuscar) throws SQLException {
        Pedido p = null;

        try {
            coneLocal = new Conexion().getCone();

            String sql = "SELECT tipo_envio,nombre_cliente,direccion,costo_base,peso_kg,fecha_registro,fecha_entrega,estado_pedido,rut_repartidor,tiempo_traslado,recargo_urgencia,prioridad_alta,jornada_entrega,requiere_firma,porcentaje_descuento FROM envio WHERE id_pedido=?";

            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ps.setInt(1,idBuscar);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                String tipoEnvio = rs.getString(1);
                String nombreCliente = rs.getString(2);
                String direccion = rs.getString(3);
                double costoBase = rs.getDouble(4);
                double pesoKg = rs.getDouble(5);
                LocalDate fechaRegistro = rs.getDate(6).toLocalDate();
                LocalDate fechaEntrega = rs.getDate(7).toLocalDate();
                char estadoPedido = rs.getString(8).charAt(0);
                String rutRepartidor = rs.getString(9);

                Repartidor repartidorEncontrado = buscarRepartidor(rutRepartidor);

                if(tipoEnvio.equals("Express")){
                    double tiempoTraslado = rs.getDouble(10);
                    double recargoUrgencia = rs.getDouble(11);
                    boolean prioridadAlta = rs.getBoolean(12);

                    p = new EnvioExpress(idBuscar,nombreCliente,direccion,costoBase,pesoKg,fechaRegistro,fechaEntrega,estadoPedido,repartidorEncontrado,tiempoTraslado,recargoUrgencia,prioridadAlta);

                }else{

                    char jornadaEntrega = rs.getString(13).charAt(0);
                    boolean requiereFirma = rs.getBoolean(14);
                    double porcentajeDescuento = rs.getDouble(15);

                    p = new EnvioProgramado(idBuscar,nombreCliente,direccion,costoBase,pesoKg,fechaRegistro,fechaEntrega,estadoPedido,repartidorEncontrado,jornadaEntrega,requiereFirma,porcentajeDescuento);

                }
            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return p;
    }

    public boolean modificarPedido(Pedido p) throws SQLException {
        boolean resp = false;

        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE envio SET tipo_envio=?, nombre_cliente=?, direccion=?, costo_base=?, peso_kg=?, fecha_registro=?, fecha_entrega=?, estado_pedido=?, rut_repartidor=?, tiempo_traslado=?, recargo_urgencia=?, prioridad_alta=?, jornada_entrega=?, requiere_firma=?, porcentaje_descuento=? WHERE id_pedido=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ps.setString(2, p.getNombreCliente());
            ps.setString(3, p.getDireccion());
            ps.setDouble(4, p.getCostoBase());
            ps.setDouble(5, p.getPesoKg());
            ps.setDate(6, Date.valueOf(p.getFechaRegistro()));
            ps.setDate(7, Date.valueOf(p.getFechaEntrega()));
            ps.setString(8, String.valueOf(p.getEstadoPedido()));

            ps.setString(9, p.getRepartidor().getRutRepartidor());

            if (p instanceof EnvioExpress e){
                ps.setString(1, "Express");

                ps.setDouble(10, e.getTiempoTraslado());
                ps.setDouble(11, e.getRecargoUrgencia());
                ps.setBoolean(12, e.isPrioridadAlta());

                ps.setNull(13, Types.VARCHAR);
                ps.setNull(14, Types.BOOLEAN);
                ps.setNull(15, Types.DOUBLE);
            } else if (p instanceof EnvioProgramado ep) {
                ps.setString(1, "Programado");

                ps.setNull(10, Types.DOUBLE);
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.BOOLEAN);

                ps.setString(13, String.valueOf(ep.getJornadaEntrega()));
                ps.setBoolean(14, ep.isRequiereFirma());
                ps.setDouble(15, ep.getPorcentajeDescuento());
            }

            ps.setInt(16, p.getIdPedido());

            int i = ps.executeUpdate();
            if (i == 1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean eliminarPedido(int idBuscar) throws SQLException {
        boolean resp = false;

        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM envio WHERE id_pedido=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ps.setInt(1, idBuscar);

            int i = ps.executeUpdate();
            if (i == 1){
                resp = true;
            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public Repartidor buscarRepartidor(String rutBuscar) throws SQLException {
        Repartidor r = null;

        try {
            coneLocal = new Conexion().getCone();

            String sql = "SELECT nombre_repartidor,telefono,patente_vehiculo FROM repartidor WHERE rut_repartidor=?";

            PreparedStatement ps = coneLocal.prepareStatement(sql);

            ps.setString(1,rutBuscar);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                String nombreRepartidor = rs.getString(1);
                int telefono = rs.getInt(2);
                String patenteVehiculo = rs.getString(3);

                r = new Repartidor(rutBuscar,nombreRepartidor,telefono,patenteVehiculo);

            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return r;
    }

    public ArrayList<Repartidor> obtenerRepartidores() throws SQLException{
        ArrayList<Repartidor> repartidores = new ArrayList<>();

        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM repartidor";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while ( rs.next() ){
                String rut_repartidor = rs.getString(1);
                String nombre_repartidor = rs.getString(2);
                int telefono = rs.getInt(3);
                String patente = rs.getString(4);

                Repartidor r = new Repartidor(
                        rut_repartidor,
                        nombre_repartidor,
                        telefono,
                        patente
                );
                repartidores.add(r);
            }

        } catch (Exception ex) {
            System.err.println( ex.getMessage() );
        } finally {
            coneLocal.close();
        }
        return repartidores;
    }

    public ArrayList<String> obtenerRutRepartidores() throws SQLException{
        ArrayList<String> listaRuts = new ArrayList<>();

        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT rut_repartidor FROM repartidor";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while ( rs.next() ){
                String rut = rs.getString("rut_repartidor");

                listaRuts.add(rut);
            }
        } catch ( Exception ex ){
            System.err.println( ex.getMessage() );
        } finally {
            coneLocal.close();
        }
        return listaRuts;
    }
}