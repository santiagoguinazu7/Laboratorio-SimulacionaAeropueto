package Tiempos;
import java.util.ArrayList;
import java.util.Arrays;
import Distrubuciones.Empirica_Discreta;
import Distrubuciones.Distribucion;
import Random.Randomizer;

public class TiempoDeArriboEtapa1 extends Rand_A {
    public TiempoDeArriboEtapa1(Randomizer randomizer) {
        super(randomizer);
    }
    @Override
    public double nextRandA(double clockInminente) {
        ArrayList<Double> probAcum = new ArrayList<>(Arrays.asList(0.35,0.8,1.0));
        ArrayList<Double> valores = new ArrayList<>(Arrays.asList(10.0,15.0,17.0));
        Distribucion empirica_discreta = new Empirica_Discreta(probAcum, valores);

        return empirica_discreta.getVariable(randomizer);
    }
}
