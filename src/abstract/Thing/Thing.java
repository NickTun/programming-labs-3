public abstract class Thing extends Entity {
    protected int weight;
    protected boolean movable;

    protected Thing(String name, Place place, int weight, boolean movable) {
        super(name, place);
        this.weight = weight;
        this.movable = movable;
    }

    public int getWeight() {
        return weight;
    }

    public boolean isMovable() {
        return movable;
    }
}
