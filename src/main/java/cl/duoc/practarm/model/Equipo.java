package cl.duoc.practarm.model;

import cl.duoc.practarm.model.Venta;

public class Equipo extends Venta {

    private boolean blindaje;
    private boolean nivel2;

    public Equipo(String codigo, String nombre, int precioBase, int cantidad, boolean blindaje, boolean nivel2) {
        super(codigo, cantidad, nombre, precioBase);
        this.blindaje = blindaje;
        this.nivel2 = nivel2;
    }

    public boolean isBlindaje() {
        return blindaje;
    }

    public void setBlindaje(boolean blindaje) {
        this.blindaje = blindaje;
    }

    public boolean isNivel2() {
        return nivel2;
    }

    public void setNivel2(boolean nivel2) {
        this.nivel2 = nivel2;
    }

    @Override
    public double calcularCosto() {
        double precio = getPrecioBase();
        if (nivel2) {
            precio = precio + 10000;
        }
        return precio * getCantidad();
    }

    @Override
    public String getTipo() {
        return "Equipo";
    }
}

