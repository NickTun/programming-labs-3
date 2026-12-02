public enum Place {
    ROOM("комната"),
    ROOF("крыша"),
    KITCHEN("кухня"),
    STAIRS("лестница"),
    YARD("двор");

    private final String caption;

    Place(String caption) {
        this.caption = caption;
    }

    public String caption() {
        return caption;
    }
}
