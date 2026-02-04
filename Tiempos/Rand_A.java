package Tiempos;
import Random.Randomizer;
public abstract class Rand_A {
    Randomizer randomizer;
    public Rand_A(Randomizer randomizer) {
        this.randomizer = randomizer;
    }
    public abstract double nextRandA(double clockInminente);
}
