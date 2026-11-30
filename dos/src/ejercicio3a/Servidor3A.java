package ejercicio3a;

import java.io.DataOutputStream;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Servidor3A {

    public static void main(String[] args) {
        int puerto = 6000;
        CasaService servicio = new CasaService();

        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("Servidor TCP esperando cliente en puerto " + puerto + "...");

            try (Socket cliente = servidor.accept();
                 ObjectInputStream entradaObjetos = new ObjectInputStream(cliente.getInputStream());
                 DataOutputStream salidaResultados = new DataOutputStream(cliente.getOutputStream())) {

                System.out.println("Cliente conectado. Recibiendo las 4 casas...");
                List<Casa> listaCasas = new ArrayList<>();

                for (int i = 0; i < 4; i++) {
                    Casa casaRecibida = (Casa) entradaObjetos.readObject();
                    listaCasas.add(casaRecibida);
                }

                String resultadoFinal = servicio.generarInformeCompleto(listaCasas);

                salidaResultados.writeUTF(resultadoFinal);
                salidaResultados.flush();
                System.out.println("Valoración enviada al cliente con éxito.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}