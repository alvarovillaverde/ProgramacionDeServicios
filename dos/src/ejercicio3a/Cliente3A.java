package ejercicio3a;

import java.io.DataInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class Cliente3A {

    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 6000;

        Casa[] casas = {
            new Casa(2, 1, false), // 200€
            new Casa(7, 4, true),  // 825€
            new Casa(3, 2, true),  // 425€
            new Casa(1, 1, false)  // 125€
        };

        try (Socket socket = new Socket(host, puerto);
             ObjectOutputStream salidaObjetos = new ObjectOutputStream(socket.getOutputStream());
             DataInputStream entradaResultados = new DataInputStream(socket.getInputStream())) {

            System.out.println("Conectado al servidor. Enviando 4 casas...");

            for (Casa casa : casas) {
                salidaObjetos.writeObject(casa);
            }
            salidaObjetos.flush();

            String informeValoracion = entradaResultados.readUTF();
            System.out.println("VALORACIÓN RECIBIDA DEL SERVIDOR");
            System.out.println(informeValoracion);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}