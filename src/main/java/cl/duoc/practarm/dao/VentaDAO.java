package cl.duoc.practarm.dao;

import cl.duoc.practarm.model.Venta;

import java.util.List;

public interface VentaDAO {

    List<Venta> obtenerTodos();

    void insertar(Venta venta);

    void eliminar(int id);
}
