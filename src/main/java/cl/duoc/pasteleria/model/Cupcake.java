package cl.duoc.pasteleria.model;

public class Cupcake extends Producto implements Regalable{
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
    public double getPrecioFinal() {
        double precio = this.getPrecioBase() * this.getCantidad();

        if (this.conCajaRegalo){
            precio += 2000;
        }
        return precio;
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
