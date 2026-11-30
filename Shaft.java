package story;
import java.util.Objects;
public final class Shaft extends Entity {
    private final Disk disk;
    private double turns;
    public Shaft(String id, Disk disk) { super(id); this.disk = Objects.requireNonNull(disk); }
    public void rotate(double amount) { disk.rotate(amount); turns += amount; }
    public double turns() { return turns; }
    @Override public String toString() { return super.toString() + " обороты=" + turns; }
    @Override public boolean equals(Object other) { return super.equals(other); }
    @Override public int hashCode() { return super.hashCode(); }
}
