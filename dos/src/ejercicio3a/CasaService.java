package ejercicio3a;

import java.util.List;

public class CasaService {

    private static final int PRECIO_HABITACION = 200;
    private static final int PRECIO_BANO = 100;
    private static final int PRECIO_TRASTERO = 100;

    public int calcularAlquiler(Casa casa) {
        int total = (casa.getHabitaciones() * PRECIO_HABITACION) + (casa.getBanos() * PRECIO_BANO);
        if (casa.isTrastero()) {
            total += PRECIO_TRASTERO;
        }
        return total;
    }

    public String generarValoracionIndividual(Casa casa) {
        int valor = calcularAlquiler(casa);
        String textoTrastero = casa.isTrastero() ? "con trastero" : "sin trastero";
        String textoBano = (casa.getBanos() == 1) ? "1 baño" : casa.getBanos() + " baño";

        return "El alquiler de la casa con " + casa.getHabitaciones() + " habitaciones, "
                + textoBano + " y " + textoTrastero + " vale: " + valor + "€";
    }

    public String generarInformeCompleto(List<Casa> casas) {
        StringBuilder sb = new StringBuilder();
        int totalAlquileres = 0;

        for (int i = 0; i < casas.size(); i++) {
            Casa c = casas.get(i);
            totalAlquileres += calcularAlquiler(c);
            sb.append(generarValoracionIndividual(c));

            if (i < casas.size() - 1) {
                sb.append(" || ");
            }
        }

        sb.append("Total de los alquileres de las casas: ").append(totalAlquileres).append("€");
        return sb.toString();
    }
}