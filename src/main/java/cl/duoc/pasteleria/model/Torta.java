package cl.duoc.pasteleria.model;

public class Torta extends Producto {

    private String relleno;
    private String masa;

    public Torta(String codigo, String nombre, int cantidad, double precioBase, Cliente cliente, String relleno, String masa) {
        super(codigo, nombre, cantidad, precioBase, cliente);
        this.setRelleno(relleno);
        this.setMasa(masa);
    }

    public String getRelleno() {
        return relleno;
    }

    public void setRelleno(String relleno) {
        if (relleno == null || relleno.isEmpty())
            throw new IllegalArgumentException("El relleno es obligatorio.");
        this.relleno = relleno;
    }

    public String getMasa() {
        return masa;
    }

    public void setMasa(String masa) {
        if (masa == null || masa.isEmpty())
            throw new IllegalArgumentException("El masa es obligatorio.");
        this.masa = masa;
    }
    @Override
    public double getPrecioFinal() {
        double precio = this.getPrecioBase();

        if (this.relleno.equals("Frambuesa")) {
            precio+= 3000;
        }
        return precio * this.getCantidad();
    }
}
