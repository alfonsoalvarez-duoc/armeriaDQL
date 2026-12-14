package cl.duoc.practarm.model;

public class Arma extends Venta{

    private boolean automatica;
    private boolean calibreAlto;

    public Arma(String codigo, int cantidad, String nombre, int precioBase, boolean automatica, boolean calibreAlto) {
        super(codigo, cantidad, nombre, precioBase);
        this.automatica = automatica;
        this.calibreAlto = calibreAlto;
    }

    public boolean isAutomatica() {
        return automatica;
    }

    public void setAutomatica(boolean automatica) {
        this.automatica = automatica;
    }

    public boolean isCalibreAlto() {
        return calibreAlto;
    }

    public void setCalibreAlto(boolean calibreAlto) {
        this.calibreAlto = calibreAlto;
    }

    @Override
    public double calcularCosto() {
        double precio = getPrecioBase();
        if (calibreAlto) {
            precio = precio * 1.2;
        }
        return precio * getCantidad();
    }

    @Override
    public String getTipo() {
        return "Arma";
    }
}
