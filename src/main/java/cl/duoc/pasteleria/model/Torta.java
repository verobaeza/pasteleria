package cl.duoc.pasteleria.model;

public class Torta extends Producto {

    private String relleno;
    private String masa;

    public Torta(String codigo, String nombre, int cantidad, double precioBase, Cliente cliente, String relleno, String masa) {
        super(codigo, nombre, cantidad, precioBase, cliente);
        this.relleno = relleno;
        this.masa = masa;
    }

    public String getRelleno() {
        return relleno;
    }

    public void setRelleno(String relleno) {
        this.relleno = relleno;
    }

    public String getMasa() {
        return masa;
    }

    public void setMasa(String masa) {
        this.masa = masa;
    }
    @Override
    public double getPrecioFinal() {
        return 0;
    }
}
