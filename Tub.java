package story;
import java.util.Objects;
public final class Tub extends Entity {
    private final Environment environment;
    private final double capacity;
    private double water;
    public Tub(String id, Environment environment, double capacity, double water) {
        super(id); this.environment = Objects.requireNonNull(environment);
        if (!Double.isFinite(capacity) || capacity <= 0 || !Double.isFinite(water) || water < 0 || water > capacity)
            throw new IllegalArgumentException("Неверный объём воды");
        this.capacity = capacity; this.water = water;
    }
    public double leak(double amount) {
        validate(amount); double added = Math.min(amount, capacity - water); water += added; return added;
    }
    public double drain(double amount) {
        validate(amount); double removed = Math.min(amount, water); water -= removed; return removed;
    }
    private static void validate(double amount) {
        if (!Double.isFinite(amount) || amount < 0) throw new IllegalArgumentException("Неверный объём");
    }
    public double water() { return water; }
    public boolean kneeDeep() { return water >= capacity * 0.5; }
    public Environment environment() { return environment; }
    @Override public String toString() { return super.toString() + " вода=" + water + "/" + capacity; }
    @Override public boolean equals(Object other) { return super.equals(other); }
    @Override public int hashCode() { return super.hashCode(); }
}
