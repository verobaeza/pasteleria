package cl.duoc.pasteleria.model;

import java.io.DataOutput;

public abstract class Producto {
    private String codigo;
    private String nombre;
    private int cantidad;
    private double precioBase;
    private Cliente cliente;

    public Producto() {
    }

    public Producto(String codigo, String nombre, int cantidad, double precioBase, Cliente cliente) {
        this.setCodigo(codigo);
        this.setNombre(nombre);
        this.setCantidad(cantidad);
        this.setPrecioBase(precioBase);
        this.setCliente(cliente);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isEmpty())
            throw new IllegalArgumentException("El codigo es obligatorio.");
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty())
            throw new IllegalArgumentException("El nombre es obligatorio.");
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0)
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
        this.cantidad = cantidad;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase <= 0)
            throw new IllegalArgumentException("El precio base debe ser mayor a 0.");
        this.precioBase = precioBase;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null)
            throw new IllegalArgumentException("El cliente es obligatorio");
        this.cliente = cliente;
    }

    public abstract double getPrecioFinal();

}
