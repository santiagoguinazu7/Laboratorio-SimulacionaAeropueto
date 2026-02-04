package Criterio;
import Principal.Servidor;
import Eventos.Evento;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class CriterioDesgaste implements Criterio {
    @Override
    public Optional<Servidor> getServer(List<Servidor> servers) {
        List<Servidor> libres = new ArrayList<>();

        // Filtrar los servidores libres
        for (Servidor server : servers) {
            if (server.getEstado() == null) {
                libres.add(server);
            }
        }
        // Si no hay ninguno libre, devolver vacío
        if (libres.isEmpty()) {
            return Optional.empty();
        }
        // Buscar el servidor con mayor desgaste y menor usabilidad
        Servidor mejorServidor = libres.getFirst();
        for (Servidor server : libres) {
            if (server.getDesgaste() > mejorServidor.getDesgaste()) {
                mejorServidor = server;
            }
        }
        return Optional.of(mejorServidor);
    }


    @Override
    public List<Evento> getCola(List<List<Evento>> colas) {
        return colas.getFirst();
    }
}

