import java.util.Objects;

public abstract class Entity {
    protected String name;
    protected Place place;
    protected boolean visible;

    protected Entity(String name, Place place) {
        this.name = name;
        this.place = place;
        this.visible = true;
    }

    public String getName() {
        return name;
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
    }

    public boolean isVisible() {
        return visible;
    }

    public void hide() {
        visible = false;
    }

    public void reveal() {
        visible = true;
    }

    public abstract String state();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Entity entity = (Entity) o;
        return name.equals(entity.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), name);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" + name + ", " + state() + "}";
    }
}
