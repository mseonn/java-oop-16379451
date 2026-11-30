package story;
import java.util.Random;
import java.util.function.Consumer;
public final class Worker extends Person {
    private int fatigue;
    private int health = 100;
    private boolean underwearOnly;
    private Illness illness = Illness.HEALTHY;
    public Worker(String id, String name, int fatigue) {
        super(id, name);
        if (fatigue < 0 || fatigue > 100) throw new IllegalArgumentException("Усталость: от 0 до 100");
        this.fatigue = fatigue;
    }
    @Override public void act(Tub tub, Lever lever, Drainage pump, Random random, Consumer<String> log) {
        Environment env = tub.environment();
        if (env.stuffiness() >= 7 && !underwearOnly) {
            underwearOnly = true;
            log.accept(name() + " снимает верхнюю одежду, остаётся в трусах. Духота не исчезает.");
        }
        if (fatigue >= 85 || health < 25) {
            fatigue = Math.max(0, fatigue - 18);
            log.accept(name() + " останавливается передохнуть.");
        } else if (tub.water() >= 35) {
            try {
                double removed = pump.drain(tub, random);
                fatigue = Math.min(100, fatigue + 9);
                log.accept(name() + " откачивает " + removed + " л воды.");
            } catch (PumpFailureException ex) {
                fatigue = Math.min(100, fatigue + 4);
                log.accept(name() + ": " + ex.getMessage() + ". Попытка не удалась, вода осталась.");
            }
        } else {
            int strength = Math.max(1, (100 - fatigue) / 10 + random.nextInt(4));
            double turns = lever.push(strength);
            fatigue = Math.min(100, fatigue + 10 + env.stuffiness());
            log.accept(name() + " шагает по дну и нажимает на рычаг. Ось и диск: +" + turns + " оборота.");
        }
        int damage = env.stuffiness() / 4 + (env.cramped() ? 1 : 0);
        if (tub.kneeDeep() && env.waterTemperature() < 15) damage += 10;
        health = Math.max(0, health - damage);
        if (health < 70 && illness == Illness.HEALTHY) {
            illness = Illness.values()[1 + random.nextInt(Illness.values().length - 1)];
            log.accept(name() + " кашляет и чихает. Состояние: " + illness + ".");
        }
        log.accept(toString());
    }
    public int fatigue() { return fatigue; }
    public int health() { return health; }
    public Illness illness() { return illness; }
    @Override public String toString() {
        return name() + ": усталость=" + fatigue + ", здоровье=" + health + ", состояние=" + illness;
    }
    @Override public boolean equals(Object other) { return super.equals(other); }
    @Override public int hashCode() { return super.hashCode(); }
}
