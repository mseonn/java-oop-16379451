package story;
public final class Disk extends Entity {
    private double turns;
    public Disk(String id) { super(id); }
    public void rotate(double amount) {
        if (!Double.isFinite(amount) || amount < 0) throw new IllegalArgumentException("Неверное вращение");
        turns += amount;
    }
    public double turns() { return turns; }
    @Override public String toString() { return super.toString() + " обороты=" + turns; }
    @Override public boolean equals(Object other) { return super.equals(other); }
    @Override public int hashCode() { return super.hashCode(); }
}
