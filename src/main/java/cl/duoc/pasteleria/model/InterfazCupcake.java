package cl.duoc.pasteleria.model;

public interface InterfazCupcake {
    boolean isRegalable();
    void setRegalable(boolean regalable);
    double calcularDescuento(double subtotal);

}
