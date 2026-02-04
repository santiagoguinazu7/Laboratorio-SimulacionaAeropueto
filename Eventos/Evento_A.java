package Eventos;
import Criterio.Criterio;
import Tiempos.Rand_A;
import Tiempos.Rand_S;
import Principal.Estadisticas;
import Principal.FEL;
import Principal.Servidor;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
public class Evento_A extends Evento{
    private Criterio criterio;
    private Rand_S tiempoSalida;
    private Rand_A tiempoArribo;
    public Evento_A(double clock, Entidad entidad, Criterio criterio, Rand_S tiempoSalida, Rand_A tiempoArribo) {
        super( clock, entidad);
        this.criterio = criterio;
        this.tiempoSalida = tiempoSalida;
        this.tiempoArribo = tiempoArribo;
    }
    @Override
    public void planificar(FEL fel, Estadisticas stats, List<List<Evento>> colas, List<Servidor> servers, HashMap<Servidor, Integer> asociados) {
        int comparador;
        Optional<Servidor> aux = criterio.getServer(servers);
        stats.setCantArribos();
        if(aux.isEmpty()){ //En caso de que exista cola para la pista
            comparador = criterio.getCola(colas).size()+1;
            criterio.getCola(colas).add(this);
            if(comparador > stats.getColaMax()) stats.setColaMax(comparador);
        }else{
            Evento_S salida = new Evento_S(this.getClock()+tiempoSalida.nextRandS(this.getClock()), this.getEntidad(), tiempoSalida);
            servers.get(servers.indexOf(aux.get())).setEstado(salida);
            servers.get(servers.indexOf(aux.get())).setDesgaste(5, 1);
            fel.insert(salida);
            stats.coleccionarOcio(this, salida, servers.indexOf(aux.get()), servers);
        }
        Evento_A arribo = new Evento_A(this.getClock()+tiempoArribo.nextRandA(this.getClock()), new Entidad(this.getEntidad().getID()+1), criterio, tiempoSalida, tiempoArribo);
        fel.insert(arribo);
    }
}
