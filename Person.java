package story;
import java.util.Random;
import java.util.function.Consumer;
public abstract class Person extends Entity {
    private final String name;
    protected Person(String id, String name) { super(id); this.name = java.util.Objects.requireNonNull(name); }
    public final String name() { return name; }
    public abstract void act(Tub tub, Lever lever, Drainage pump, Random random, Consumer<String> log);
    @Override public String toString() { return super.toString() + " имя=" + name; }
}
