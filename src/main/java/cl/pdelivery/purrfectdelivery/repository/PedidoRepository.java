package cl.pdelivery.purrfectdelivery.repository;

import cl.pdelivery.purrfectdelivery.model.EnvioExpress;
import cl.pdelivery.purrfectdelivery.model.EnvioProgramado;
import cl.pdelivery.purrfectdelivery.model.Pedido;
import cl.pdelivery.purrfectdelivery.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

public class PedidoRepository {
    private Connection coneLocal;

    public PedidoRepository() {
    }

    public boolean registrarPedido(Pedido p) throws SQLException {
        boolean resp = false;

        try {
            coneLocal = new Conexion().getCone();
            String sql = "INSERT INTO purrrfectdelivery VALUES(NULL,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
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
            } else if (p instanceof EnvioProgramado p) {
                ps.setString(1, "Programado");

                ps.setNull(10, Types.DOUBLE);
                ps.setNull(11, Types.DOUBLE);
                ps.setNull(12, Types.BOOLEAN);

                ps.setString(13, String.valueOf(p.getJornadaEntrega()));
                ps.setBoolean(14, p.isRequiereFirma());
                ps.setDouble(15, p.getPorcentajeDescuento());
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
            String sql = "UPDATE purrrfectdelivery SET tipo_envio=?, nombre_cliente=?, direccion=?, costo_base=?, peso_kg=?, fecha_registro=?, fecha_entrega=?, estado_pedido=?, rut_repartidor=?, tiempo_traslado=?, recargo_urgencia=?, prioridad_alta=?, jornada_entrega=?, requiere_firma=?, porcentaje_descuento=? WHERE id_pedido=?";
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
            } else if (p instanceof EnvioProgramado p) {
                ps.setString(1, "Programado");

                ps.setNull(13, Types.DOUBLE);
                ps.setNull(14, Types.DOUBLE);
                ps.setNull(15, Types.BOOLEAN);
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
            String sql = "DELETE FROM purrrfectdelivery WHERE id_pedido=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);:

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
}