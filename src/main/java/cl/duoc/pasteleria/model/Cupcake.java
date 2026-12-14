package cl.duoc.pasteleria.model;

public class Cupcake extends Producto implements InterfazCupcake {
    private String cobertura;
    private boolean conCajaRegalo;

    public Cupcake(String codigo, String nombre, int cantidad, double precioBase, Cliente cliente, String cobertura, boolean conCajaRegalo) {
        super(codigo, nombre, cantidad, precioBase, cliente);
        this.setCobertura(cobertura);
        this.setConCajaRegalo(conCajaRegalo);
    }

    public String getCobertura() {
        return cobertura;
    }

    public void setCobertura(String cobertura) {
        if (cobertura == null || cobertura.isEmpty())
            throw new IllegalArgumentException("La cobertura es obligatoria.");
        this.cobertura = cobertura;
    }

    public boolean isConCajaRegalo() {
        return conCajaRegalo;
    }

    public void setConCajaRegalo(boolean conCajaRegalo) {
        this.conCajaRegalo = conCajaRegalo;
    }

    @Override
    public double calcularDescuento(double subtotal) {

        double porcentajeDescuento;

        if (this.getCantidad() < 3) {
            porcentajeDescuento = 0;
        } else if (this.getCantidad() <= 5) {
            porcentajeDescuento = 0.05;
        } else if (this.getCantidad() <= 9) {
            porcentajeDescuento = 0.10;
        } else {
            porcentajeDescuento = 0.15;
        }

        return subtotal * porcentajeDescuento;
    }

    @Override
    public double getPrecioFinal() {
        double subtotal = this.getPrecioBase() * this.getCantidad();

        if (this.conCajaRegalo){
            subtotal += 2000;
        }

        return subtotal-calcularDescuento(subtotal);
    }

    @Override
    public boolean isRegalable() {
        return conCajaRegalo;
    }

    @Override
    public void setRegalable(boolean regalable) {
        this.conCajaRegalo = regalable;
    }
}
