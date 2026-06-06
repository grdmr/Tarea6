package tarea6;

public class Tarea6EDClase {

    public void aplicarDescuento(double precioProducto, int numProductos) {
        double totalPagarl;
        if (numProductos > TOTAL_PRODUCTOS) {
            precioProducto -= 5;
        }
        if (numProductos != 0) {
            totalPagarl = precioProducto * 0.8;
            mostrarResultado(totalPagarl);
        } else {
            totalPagarl = precioProducto * 0.95;
            mostrarResultado(totalPagarl);

        }
    }
    public static final int TOTAL_PRODUCTOS = 3;

    public void mostrarResultado(double totalPagarl) {
        System.out.println("El total a pagar es:" + totalPagarl);
        System.out.println("Enviado");
    }
}