package story;
public record Environment(boolean dark, boolean cramped, int stuffiness, int waterTemperature) {
    public Environment {
        if (stuffiness < 0 || stuffiness > 10) throw new IllegalArgumentException("Духота: от 0 до 10");
    }
}
