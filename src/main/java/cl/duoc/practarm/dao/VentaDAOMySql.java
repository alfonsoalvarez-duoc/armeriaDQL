package cl.duoc.practarm.dao;

import cl.duoc.practarm.database.ConexionBD;
import cl.duoc.practarm.model.Arma;
import cl.duoc.practarm.model.Equipo;
import cl.duoc.practarm.model.Venta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VentaDAOMySql implements VentaDAO{
    @Override
    public List<Venta> obtenerTodos() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ventas";

        try (Connection con = ConexionBD.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Venta venta;
                if (rs.getString("tipo").equals("Arma")) {
                    venta = new Arma(rs.getString("codigo"), rs.getInt("cantidad"), rs.getString("nombre"),
                            rs.getInt("precio_base"),
                            rs.getBoolean("automatica"), rs.getBoolean("calibre_alto"));
                } else {
                    venta = new Equipo(rs.getString("codigo"), rs.getString("nombre"),
                            rs.getInt("precio_base"), rs.getInt("cantidad"),
                            rs.getBoolean("blindaje"), rs.getBoolean("nivel2"));
                }
                venta.setId(rs.getInt("id"));
                lista.add(venta);
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al leer las ventas", e);
        }
        return lista;
    }

    @Override
    public void insertar(Venta venta) {
        String sql;
        if (venta instanceof Arma) {
            sql = "INSERT INTO ventas (tipo, codigo, nombre, precio_base, cantidad, estado, automatica, calibre_alto) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        } else {
            sql = "INSERT INTO ventas (tipo, codigo, nombre, precio_base, cantidad, estado, blindaje, nivel2) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        }

        try (Connection con = ConexionBD.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, venta.getTipo());
            ps.setString(2, venta.getCodigo());
            ps.setString(3, venta.getNombre());
            ps.setInt(4, venta.getPrecioBase());
            ps.setInt(5, venta.getCantidad());
            ps.setString(6, venta.getEstado());

            if (venta instanceof Arma a) {
                ps.setBoolean(7, a.isAutomatica());
                ps.setBoolean(8, a.isCalibreAlto());
            } else if (venta instanceof Equipo eq) {
                ps.setBoolean(7, eq.isBlindaje());
                ps.setBoolean(8, eq.isNivel2());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar la venta", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM ventas WHERE id = ?";

        try (Connection con = ConexionBD.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar la venta", e);
        }
    }
}
