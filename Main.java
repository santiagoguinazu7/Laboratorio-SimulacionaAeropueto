import Asociador.AsociadorN;
import Criterio.CriterioDesgaste;
import Tiempos.TiempoEntreArribo;
import Tiempos.TiempoDeSalida;
import Random.Random_1;
import Principal.Replicador;
public class Main {
    public static void main(String[] args) {
        Replicador replicador = new Replicador.Builder().tiempoSimulacion(40320).
                replicaciones(50).servers(2).colas(1)
                .asociador(new AsociadorN()).criterio(new CriterioDesgaste())
                .tiempoArribos(new TiempoEntreArribo(new Random_1()))
                .tiempoSalidas(new TiempoDeSalida(new Random_1())).build();
        replicador.replicar();
    }
}