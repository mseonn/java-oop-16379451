package story;
import java.util.Objects;
/** Identity is immutable: changing health or water does not change equality. */
public abstract class Entity {
    private final String id;
    protected Entity(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Пустой идентификатор");
        this.id = id;
    }
    public final String id() { return id; }
    @Override public boolean equals(Object other) {
        return other != null && getClass() == other.getClass() && id.equals(((Entity) other).id);
    }
    @Override public int hashCode() { return Objects.hash(getClass(), id); }
    @Override public String toString() { return getClass().getSimpleName() + "[" + id + "]"; }
}
