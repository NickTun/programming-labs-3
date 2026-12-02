import java.util.Objects;

public class Karlsson extends Person implements Flyable {
    private Propeller propeller;
    private int hunger;
    private boolean flying;
    private int jamLevel;

    public Karlsson(String name) {
        super(name, Place.ROOF, Mood.PROUD);
        this.propeller = new Propeller();
        this.hunger = 50;
        this.flying = false;
        this.jamLevel = 0;
    }

    public Propeller getPropeller() {
        return propeller;
    }

    public int getHunger() {
        return hunger;
    }

    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    public int getJamLevel() {
        return jamLevel;
    }

    public void jam() {
        propeller.jam();
        jamLevel = 100;
    }

    @Override
    public void takeOff() {
        if (!propeller.spin()) {
            throw new PropellerJammedException(getName());
        }
        flying = true;
        reveal();
        energy -= 5;
        System.out.println("[Карлсон] заводит пропеллер (" + propeller.getRpm() + " об/мин) и взлетает");
    }

    @Override
    public void flyTo(Place place) {
        if (!flying) {
            takeOff();
        }
        setPlace(place);
        System.out.println("[Карлсон] летит: " + place.caption());
    }

    @Override
    public void land() {
        flying = false;
        System.out.println("[Карлсон] приземляется");
    }

    @Override
    public boolean isFlying() {
        return flying;
    }

    public void interrupt(Person person) {
        System.out.println("[Карлсон] перебивает " + person.getName() + ": Привет! Это я!");
        person.setMood(Mood.SURPRISED);
    }

    public void boast() {
        speak("Я мужчина в самом расцвете сил!");
        hunger += 10;
        mood = Mood.PROUD;
    }

    @Override
    public void playRole(World world) {
        takeOff();
        flyTo(Place.ROOM);
        land();
        world.log("Карлсон в комнате Малыша");
        Person malysh = world.find("Малыш");
        if (malysh != null) {
            interrupt(malysh);
        }
        boast();
    }

    @Override
    public String state() {
        String prop = propeller.isJammed() ? "заклинен" : propeller.getRpm() + " об/мин";
        return mood.caption() + ", голод " + hunger + ", пропеллер: " + prop;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Karlsson karlsson = (Karlsson) o;
        return getName().equals(karlsson.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName());
    }

    @Override
    public String toString() {
        return "Karlsson{" + getName() + ", " + state() + "}";
    }
}
