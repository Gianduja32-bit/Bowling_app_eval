public class Roll {
    private final int pins;

    public Roll(int pins) {
        if (pins < 0 || pins > 10) {
            throw new IllegalArgumentException("Le nombre de quilles doit être entre 0 et 10");
        }
        this.pins = pins;
    }

    public int getPins() {
        return pins;
    }

    @Override
    public String toString() {
        return pins == 0 ? "-" : String.valueOf(pins);
    }
}
