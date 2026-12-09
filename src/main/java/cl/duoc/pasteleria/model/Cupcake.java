package cl.duoc.pasteleria.model;

public class Cupcake extends Producto implements Regalable{
    private String cobertura;
    private boolean conCajaRegalo;

    public Cupcake(String codigo, String nombre, int cantidad, double precioBase, Cliente cliente, String cobertura, boolean conCajaRegalo) {
        super(codigo, nombre, cantidad, precioBase, cliente);
        this.cobertura = cobertura;
        this.conCajaRegalo = conCajaRegalo;
    }

    public String getCobertura() {
        return cobertura;
    }

    public void setCobertura(String cobertura) {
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
        return 0;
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
