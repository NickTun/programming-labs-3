import java.util.Objects;

public class Malysh extends Person {
    private Wish wish;
    private boolean lonely;
    private int dreamPower;

    public Malysh(String name, int dreamPower) {
        super(name, Place.ROOM, Mood.LONELY);
        this.dreamPower = dreamPower;
        this.wish = new Wish("собака", dreamPower);
        this.lonely = true;
    }

    public Wish getWish() {
        return wish;
    }

    public boolean isLonely() {
        return lonely;
    }

    public void setLonely(boolean lonely) {
        this.lonely = lonely;
    }

    public int getDreamPower() {
        return dreamPower;
    }

    public void dream() {
        speak("Вот если бы у меня была собака...");
        System.out.println("   мечта: " + wish.what() + ", сила " + wish.intensity() + " из 100");
        if (wish.isStrong()) {
            System.out.println("   Малыш не может думать ни о чём другом");
        }
    }

    public void shakeHead() {
        speak("Малыш покачал головой.");
    }

    public void remember(Entity entity) {
        speak("Он вспомнил: " + entity.getName() + ".");
    }

    public void showTo(Entity target, Person... witnesses) throws EntityNotVisibleException {
        speak("Вот сейчас, когда " + target.getName() + " здесь, вы сможете убедиться, что он существует");
        for (Person witness : witnesses) {
            witness.observe(target);
        }
        speak("Ну что, теперь вы верите?");
        mood = Mood.JOYFUL;
    }

    @Override
    public void playRole(World world) {
        dream();
        shakeHead();
        for (Thing thing : world.getRoom().getThings()) {
            remember(thing);
        }
        world.log("Малыш один в комнате, настроение: " + mood.caption());
    }

    @Override
    public String state() {
        return mood.caption() + ", мечта: " + wish.what() + " (" + wish.intensity() + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Malysh malysh = (Malysh) o;
        return dreamPower == malysh.dreamPower && getName().equals(malysh.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName(), dreamPower);
    }

    @Override
    public String toString() {
        return "Malysh{" + getName() + ", " + state() + "}";
    }
}
