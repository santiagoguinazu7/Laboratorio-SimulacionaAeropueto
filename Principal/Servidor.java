package Principal;
import Distrubuciones.Distribucion;
import Distrubuciones.Normal;
import Random.Random_1;
import Eventos.Evento;
public class Servidor {
    private Evento estado;
    private double desgaste;;
    public Servidor(){
        this.estado=null;
        this.desgaste=3000;
    }
    public Evento getEstado() {
        return estado;
    }
    public void setEstado(Evento estado) {
        this.estado = estado;
    }
    public void setDesgaste(int media, int desviacion){
        Distribucion normal = new Normal(media,desviacion);
        desgaste = desgaste - normal.getVariable(new Random_1());
    }
    public double getDesgaste() {
        return desgaste;
    }
}
