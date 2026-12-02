public interface Flyable {
    void takeOff();

    void flyTo(Place place);

    void land();

    boolean isFlying();
}
