package tcpSupermercado;

import java.util.ArrayList;
import java.util.List;

public class ProductoServicio {

    public static ArrayList<Producto> generarCarritoCompra() {
        ArrayList<Producto> productos = new ArrayList<>();
        int cantidad = (int) (Math.random() * 5) + 1;

        for (int i = 0; i < cantidad; i++) {
            productos.add(new Producto());
        }
        return productos;
    }

    public static String generarTicket(List<Producto> lista) {
        double subtotal = 0;
        StringBuilder sb = new StringBuilder();

        for (Producto p : lista) {
            double totalLinea = p.getPrecio() * p.getUnidades();
            subtotal += totalLinea;
            sb.append(String.format("- %s x%d (%.2f€/ud) = %.2f€\n",
                    p.getNombre(), p.getUnidades(), p.getPrecio(), totalLinea));
        }

        double totalConIva = subtotal * 1.21;
        sb.append(String.format("\nSubtotal: %.2f€\nTotal con IVA (21%%): %.2f€", subtotal, totalConIva));
        return sb.toString();
    }
}