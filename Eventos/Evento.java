package Eventos;
import Principal.Servidor;
import Principal.FEL;
import Principal.Estadisticas;
import java.util.HashMap;
import java.util.List;
public abstract class Evento {
    private final Entidad entidad;
    private final double clock;
    public abstract void planificar(FEL fel, Estadisticas stats, List<List<Evento>> cola, List<Servidor> servers, HashMap<Servidor, Integer> asociados);
    public Evento( double clock, Entidad entidad) {
        this.entidad = entidad;
        this.clock = clock;
    }
    public Entidad getEntidad() {
        return entidad;
    }
    public double getClock() {
        return clock;
    }
}
