package story;
public enum Illness {
    HEALTHY("здоров"), COLD("кашель и чихание"), RHEUMATISM("болят суставы"),
    CATARRH("катар дыхательных путей"), FLU("грипп"), PNEUMONIA("воспаление лёгких");
    private final String text;
    Illness(String text) { this.text = text; }
    @Override public String toString() { return text; }
}
