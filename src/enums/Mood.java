public enum Mood {
    CALM("спокойный"),
    JOYFUL("радостный"),
    SAD("грустный"),
    LONELY("одинокий"),
    PROUD("гордый"),
    HUNGRY("голодный"),
    SURPRISED("удивлённый"),
    ANNOYED("недовольный");

    private final String caption;

    Mood(String caption) {
        this.caption = caption;
    }

    public String caption() {
        return caption;
    }
}
