package Random;
import java.util.Random;
public class Random_1 implements Randomizer{
    private Random random;

    public Random_1() {
        this.random = new Random();
    }
    @Override
    public double nextDouble() {
        return this.random.nextDouble();
    }
}
