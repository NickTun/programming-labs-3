public abstract class Adult extends Person {
    protected boolean busy;
    protected int patience;

    protected Adult(String name, Mood mood, int patience) {
        super(name, Place.ROOM, mood);
        this.busy = true;
        this.patience = patience;
    }

    public boolean isBusy() {
        return busy;
    }

    public void setBusy(boolean busy) {
        this.busy = busy;
    }

    public int getPatience() {
        return patience;
    }

    public void confirm(Entity entity) {
        beliefs.put(entity.getName(), true);
        mood = Mood.SURPRISED;
        System.out.println("[" + getName() + "] " + entity.getName() + " действительно существует!");
    }

    public void forbid(String what) {
        System.out.println("[" + getName() + "] " + what + " нельзя.");
        patience -= 10;
    }
}
