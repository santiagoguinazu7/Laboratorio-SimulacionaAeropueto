package Asociador;
import Eventos.Evento;
import Principal.Servidor;
import java.util.HashMap;
import java.util.List;
public class AsociadorN implements Asociador{
    HashMap<Servidor, Integer> asociacion = new HashMap<>();
    //Asocio los N servidores a unica cola
    public HashMap<Servidor, Integer> asociar(List<Servidor> servers, List<List<Evento>> colas){
        for (Servidor server : servers) {
            asociacion.put(server, 0);
        }
        return asociacion;
    }
}
