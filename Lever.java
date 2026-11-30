package story;
import java.util.Objects;
public final class Lever extends Entity {
    private final Shaft shaft;
    public Lever(String id, Shaft shaft) { super(id); this.shaft = Objects.requireNonNull(shaft); }
    public double push(int strength) {
        if (strength < 0) throw new IllegalArgumentException("Отрицательная сила");
        double turns = strength / 10.0;
        shaft.rotate(turns);
        return turns;
    }
    @Override public String toString() { return super.toString() + " ось=" + shaft.id(); }
    @Override public boolean equals(Object other) { return super.equals(other); }
    @Override public int hashCode() { return super.hashCode(); }
}
