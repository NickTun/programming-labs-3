import java.util.HashMap;
import java.util.Map;

public abstract class Person extends Entity implements Observer {
    protected Mood mood;
    protected int energy;
    protected Map<String, Boolean> beliefs;

    protected Person(String name, Place place, Mood mood) {
        super(name, place);
        this.mood = mood;
        this.energy = 100;
        this.beliefs = new HashMap<>();
    }

    public Mood getMood() {
        return mood;
    }

    public void setMood(Mood mood) {
        this.mood = mood;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    @Override
    public void observe(Entity entity) throws EntityNotVisibleException {
        if (entity == null || !entity.isVisible()) {
            throw new EntityNotVisibleException(getName(), entity == null ? "пустота" : entity.getName());
        }
        beliefs.put(entity.getName(), true);
        mood = Mood.SURPRISED;
        energy -= 5;
        System.out.println("[" + getName() + "] видит " + entity.getName() + " своими глазами");
    }

    @Override
    public boolean believes(String who) {
        return Boolean.TRUE.equals(beliefs.get(who));
    }

    public void doubt(String who) {
        beliefs.put(who, false);
    }

    public void speak(String text) {
        System.out.println("[" + getName() + "] " + text);
    }

    @Override
    public String state() {
        return mood.caption() + ", энергия " + energy;
    }

    public abstract void playRole(World world);
}
