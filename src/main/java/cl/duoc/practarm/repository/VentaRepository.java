package cl.duoc.practarm.repository;

import cl.duoc.practarm.dao.VentaDAO;
import cl.duoc.practarm.model.Venta;

import java.util.List;

public class VentaRepository {

    private List<Venta> ventas;
    private VentaDAO dao;

    public VentaRepository(VentaDAO dao) {
        this.dao = dao;
        this.ventas = dao.obtenerTodos();
    }

    public List<Venta> listar() {
        return ventas;
    }

    public void agregar(Venta venta) {
        for (Venta v : ventas) {
            if (v.getCodigo().equals(venta.getCodigo())) {
                throw new IllegalArgumentException("Ya existe una venta con el código " + venta.getCodigo());
            }
        }
        dao.insertar(venta);
        ventas = dao.obtenerTodos();
    }

    public void eliminar(int id) {
        dao.eliminar(id);
        ventas.removeIf(v -> v.getId() == id);
    }
}