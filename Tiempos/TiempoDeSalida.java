package Tiempos;
import Distrubuciones.Uniforme;
import Random.Randomizer;
public class TiempoDeSalida extends Rand_S {
    public TiempoDeSalida(Randomizer randomizer) {
        super(randomizer);
    }
    @Override
    public double nextRandS(double clockInminente) {
        Uniforme uniforme = new Uniforme(10, 25);
        return uniforme.getVariable(randomizer);
    }
}
