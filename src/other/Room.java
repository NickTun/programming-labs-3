import java.util.ArrayList;
import java.util.Objects;

public class Room {
    private String name;
    private ArrayList<Thing> things;
    private boolean windowOpen;
    private int temperature;

    public Room(String name) {
        this.name = name;
        this.things = new ArrayList<>();
        this.windowOpen = false;
        this.temperature = 20;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Thing> getThings() {
        return things;
    }

    public boolean isWindowOpen() {
        return windowOpen;
    }

    public void openWindow() {
        windowOpen = true;
        temperature -= 3;
    }

    public void closeWindow() {
        windowOpen = false;
    }

    public int getTemperature() {
        return temperature;
    }

    public void put(Thing thing) {
        things.add(thing);
        thing.setPlace(Place.ROOM);
    }

    public boolean contains(Entity entity) {
        return things.contains(entity);
    }

    public Thing getThing(String name) {
        for (Thing thing : things) {
            if (thing.getName().equals(name)) {
                return thing;
            }
        }
        return null;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Room room = (Room) o;
        return name.equals(room.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Room{" + name + ", предметов: " + things.size() + "}";
    }
}
