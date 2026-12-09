package tcpSupermercado;

import java.io.DataOutputStream;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {
    public static void main(String[] args) {
        int puerto = 6000;

        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor TCP esperando cliente en puerto " + puerto + "...");

            try (Socket cliente = servidor.accept();
                 ObjectInputStream entradaObjetos = new ObjectInputStream(cliente.getInputStream());
                 DataOutputStream salidaResultados = new DataOutputStream(cliente.getOutputStream())) {

                System.out.println("Cliente conectado. Recibiendo carrito...");

                ArrayList<Producto> listaProductos = (ArrayList<Producto>) entradaObjetos.readObject();

                String ticket = ProductoServicio.generarTicket(listaProductos);
                System.out.println("Ticket calculado:\n" + ticket);

                // Enviamos el resultado al cliente
                salidaResultados.writeUTF(ticket);
                salidaResultados.flush();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}