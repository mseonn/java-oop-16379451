package story;
import java.util.Random;
public final class Pump extends Entity implements Drainage {
    private final double rate;
    private final double failureChance;
    private int failures;
    public Pump(String id, double rate, double failureChance) {
        super(id);
        if (!Double.isFinite(rate) || rate <= 0 || !Double.isFinite(failureChance) || failureChance < 0 || failureChance > 1)
            throw new IllegalArgumentException("Неверные параметры насоса");
        this.rate = rate; this.failureChance = failureChance;
    }
    @Override public double drain(Tub tub, Random random) throws PumpFailureException {
        if (random.nextDouble() < failureChance) {
            failures++;
            throw new PumpFailureException("клапан временно заклинило");
        }
        return tub.drain(rate);
    }
    public int failures() { return failures; }
    @Override public String toString() { return super.toString() + " сбоев=" + failures; }
    @Override public boolean equals(Object other) { return super.equals(other); }
    @Override public int hashCode() { return super.hashCode(); }
}
