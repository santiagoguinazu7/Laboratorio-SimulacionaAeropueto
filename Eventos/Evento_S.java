package Eventos;
import Tiempos.*;
import Principal.Estadisticas;
import Principal.FEL;
import Principal.Servidor;
import java.util.HashMap;
import java.util.List;
public class Evento_S extends Evento{
    private Rand_S tiempoSalida;
    public Evento_S(double clock, Entidad entidad, Rand_S tiempoSalida) {
        super( clock, entidad);
        this.tiempoSalida = tiempoSalida;
    }
    @Override
    public void planificar(FEL fel, Estadisticas stats, List<List<Evento>> colas, List<Servidor> servers, HashMap<Servidor, Integer> asociados) {
        int i = 0;
        int comparador;
        stats.setCantSalidas();
        for (Servidor servidor : servers) { //determino que servidor esta atendiendo este evento
            if (servidor.getEstado() == this) {
                i = asociados.get(servidor);
            }
        }
        if(colas.get(i).isEmpty()){
            for (Servidor server : servers) {
                if (server.getEstado() == this){
                    server.setEstado(null); //libero la pista
                    i = servers.indexOf(server);
                }
            }
            stats.setUltimaSalida(i,this.getClock());
        }else{ //existe una cola
            Evento_A arribo = (Evento_A) colas.get(i).getFirst();
            colas.get(i).removeFirst();
            comparador = colas.get(i).size();
            Evento_S salida = new Evento_S(this.getClock()+tiempoSalida.nextRandS(this.getClock()), arribo.getEntidad(), tiempoSalida); // El tiempo en el que los pasajeros descienden
            if( comparador != 0 && comparador < stats.getColaMin()) stats.setColaMin(comparador);
            for (Servidor server : servers) {
                if (server.getEstado() == this){
                    server.setEstado(salida);
                    i = servers.indexOf(server);
                }
            }
            servers.get(i).setDesgaste(5,1);
            fel.insert(salida);
            stats.coleccionarEspera(this, arribo, salida);
        }
    }
}
