public record Wish(String what, int intensity) {
    public Wish {
        if (what == null || what.isBlank()) {
            throw new IllegalArgumentException("пустое желание");
        }
        if (intensity < 0 || intensity > 100) {
            throw new IllegalArgumentException("сила желания вне диапазона 0..100: " + intensity);
        }
    }

    public boolean isStrong() {
        return intensity > 70;
    }
}
