package cl.duoc.practarm.model;

public abstract class Venta implements ConResumen {
    private int id;
    private String codigo;
    private String nombre;
    private int precioBase;
    private int cantidad;
    private String estado;

    public Venta(String codigo, int cantidad, String nombre, int precioBase) {
        setCodigo(codigo);
        this.nombre = nombre;
        setPrecioBase(precioBase);
        setCantidad(cantidad);
        this.estado = "Pendiente";
    }

    public abstract double calcularCosto();

    public abstract String getTipo();

    @Override
    public String resumen() {
        return codigo + " | " + nombre + " | " + cantidad + " u. | $" + Math.round(calcularCosto()) + " | " + estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo.isEmpty()){
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(int precioBase) {
        if(precioBase <= 0){
            throw new IllegalArgumentException("El precio base debe ser mayor a 0");
        }
        this.precioBase = precioBase;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 1 || cantidad > 10){
            throw new IllegalArgumentException("El cantidad debe ser de 1 a 10");
        }
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

}

