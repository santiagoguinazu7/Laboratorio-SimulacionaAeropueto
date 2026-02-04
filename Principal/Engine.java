package Principal;
import Asociador.*;
import Eventos.*;
import Tiempos.*;
import Criterio.Criterio;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public class Engine {
    private final double tiempoSimulacion;
    private FEL fel;
    private List<List<Evento>> cola;
    private Estadisticas stats;
    private List<Servidor> servers;
    private Rand_S tiempoSalidas;
    private Rand_A tiempoArribos;
    private HashMap<Servidor, Integer> asociados;
    private Criterio criterio;

    public Engine(Builder build){
        this.fel = new FEL(new ArrayList<>());
        this.stats = new Estadisticas(build.cantServer, build.tiempoSimulacion);
        this.servers = new ArrayList<>();
        this.cola = new ArrayList<>();
        this.tiempoSimulacion = build.tiempoSimulacion;
        this.tiempoArribos = build.tiempoArribos;
        this.tiempoSalidas = build.tiempoSalidas;
        this.criterio = build.criterio;

        for (int i = 0; i < build.cantColas; i++) {
            cola.add(new ArrayList<>());
        }

        for (int i = 0; i < build.cantServer; i++) {
            servers.add(new Servidor());
        }
        this.asociados = build.asociador.asociar(servers, cola);
    }
    public int getCantServers() {
        return servers.size();
    }
    public void run(){
        Evento_A primerArribo = new Evento_A(0, new Entidad(1), criterio,tiempoSalidas, tiempoArribos);
        fel.insert(primerArribo);
        while(fel.getInminentClock()<= tiempoSimulacion ){
            Evento evento = fel.getInminent();
            evento.planificar(fel, stats, cola, servers, asociados);
        }
        for (List<Evento> colas: cola) {
            for (Evento evt: colas) {
                stats.coleccionarTiempoEnServer(tiempoSimulacion, evt.getClock());
            }
        }
        stats.verificadorEstadisticas(servers, tiempoSimulacion);
    }
    public Estadisticas getStats() {
        return stats;
    }
    public static class Builder { //Utiliza valores por defecto en caso de que no se cargue ningun valor
        private Double tiempoSimulacion;
        private Integer cantColas;
        private Integer cantServer;
        private Rand_A tiempoArribos;
        private Rand_S tiempoSalidas;
        private Criterio criterio;
        private Asociador asociador;
        public Engine.Builder tiempoSimulacion(double tiempoSimulacion){
            this.tiempoSimulacion = tiempoSimulacion;
            return this;
        }
        public Engine.Builder colas(int cantColas){
            this.cantColas = cantColas;
            return this;
        }
        public Engine.Builder servers(int cantServers){
            this.cantServer = cantServers;
            return this;
        }
        public Engine.Builder tiempoArribos(Rand_A tiempoArribos){
            this.tiempoArribos = tiempoArribos;
            return this;
        }
        public Engine.Builder tiempoSalidas(Rand_S tiempoSalidas){
            this.tiempoSalidas = tiempoSalidas;
            return this;
        }
        public Engine.Builder criterio(Criterio criterio){
            this.criterio = criterio;
            return this;
        }
        public Engine.Builder asociador(Asociador asociador){
            this.asociador = asociador;
            return this;
        }
        public Engine build(){
            if(tiempoSimulacion == null || tiempoSimulacion < 0){
                tiempoSimulacion = 40320.0;
            }
            if(cantColas == null || cantColas < 1){
                cantColas = 1;
            }

            if (cantServer == null || cantServer < 1){
                cantServer = 1;
            }

            if(asociador == null || (cantServer > cantColas && asociador instanceof Asociador1)){
                asociador = new Asociador1();
            }
            return new Engine(this);
        }
    }
}
