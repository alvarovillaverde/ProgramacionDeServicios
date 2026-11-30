package ejercicio3a;

import java.io.Serializable;

public class Casa implements Serializable {
    private static final long serialVersionUID = 1L;

    private int habitaciones;
    private int banos;
    private boolean trastero;

    public Casa() {
    }

    public Casa(int habitaciones, int banos, boolean trastero) {
        this.habitaciones = habitaciones;
        this.banos = banos;
        this.trastero = trastero;
    }

    public int getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(int habitaciones) {
        this.habitaciones = habitaciones;
    }

    public int getBanos() {
        return banos;
    }

    public void setBanos(int banos) {
        this.banos = banos;
    }

    public boolean isTrastero() {
        return trastero;
    }

    public void setTrastero(boolean trastero) {
        this.trastero = trastero;
    }
}