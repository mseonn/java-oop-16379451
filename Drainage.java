package story;
import java.util.Random;
/** A worker depends on this contract, not on a concrete pump. */
public interface Drainage {
    double drain(Tub tub, Random random) throws PumpFailureException;
}
