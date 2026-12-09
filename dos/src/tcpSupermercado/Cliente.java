package tcpSupermercado;

import java.io.DataInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class Cliente {
    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 6000;

        ArrayList<Producto> productos = ProductoServicio.generarCarritoCompra();

        try (Socket socket = new Socket(host, puerto);
             ObjectOutputStream salidaObjetos = new ObjectOutputStream(socket.getOutputStream());
             DataInputStream entradaResultados = new DataInputStream(socket.getInputStream())) {

            System.out.println("--- CARRITO GENERADO (" + productos.size() + " productos) ---");
            Producto.mostrarInfo(productos);

            // Enviamos la lista completa de una sola vez
            salidaObjetos.writeObject(productos);
            salidaObjetos.flush();

            // Recibimos el ticket calculado
            String informeValoracion = entradaResultados.readUTF();
            System.out.println("\n--- TICKET RECIBIDO DEL SERVIDOR ---");
            System.out.println(informeValoracion);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}