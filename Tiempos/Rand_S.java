package Tiempos;
import Random.Randomizer;
public abstract class Rand_S {
    Randomizer randomizer;
    public Rand_S(Randomizer randomizer) {
        this.randomizer = randomizer;
    }
    public abstract double nextRandS(double clockInminente);
}
