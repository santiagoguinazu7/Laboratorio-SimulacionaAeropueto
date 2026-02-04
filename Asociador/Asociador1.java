package Asociador;
import Principal.Servidor;
import Eventos.Evento;
import java.util.HashMap;
import java.util.List;
public class Asociador1 implements Asociador {
    HashMap<Servidor, Integer> asociacion = new HashMap<>();
 //Asocio un servidor a una cola
    public HashMap<Servidor, Integer> asociar(List<Servidor> servers, List<List<Evento>> colas){
        for (int i = 0; i < servers.size(); i++) {
            asociacion.put(servers.get(i), i);
        }
        return asociacion;
    }
}
