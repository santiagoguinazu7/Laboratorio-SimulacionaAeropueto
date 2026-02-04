package Principal;
import java.util.List;
import Eventos.Evento;
public class FEL {
    private List<Evento> fel;
    public FEL(List<Evento> fel) {
        this.fel = fel;
    }
    public void insert(Evento evt){
        int i=0;
        while (i < fel.size() && ((evt.getClock() > fel.get(i).getClock()) || (evt.getClock() == fel.get(i).getClock() ))) {
            i++;
        }
        fel.add(i, evt);
    }
    public double getInminentClock(){
        return fel.getFirst().getClock();
    }
    public Evento getInminent(){
        Evento evt = fel.getFirst();
        fel.removeFirst();
        return evt;
    }
}
