package cl.pdelivery.purrfectdelivery.repository;

import cl.pdelivery.purrfectdelivery.model.Pedido;
import cl.pdelivery.purrfectdelivery.utils.Conexion;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class PedidoRepository {
    private Connection coneLocal;

    public PedidoRepository() {
    }

    public boolean registrarPedido(Pedido p) throws SQLException {
        boolean resp = false;

        try {
            coneLocal = new Conexion().getCone();
            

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


        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }
}