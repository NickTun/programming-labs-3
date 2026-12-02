import java.util.Objects;

public class Betan extends Sibling {
    private boolean musicOn;

    public Betan(String name) {
        super(name, 14, true);
        this.musicOn = true;
    }

    public boolean isMusicOn() {
        return musicOn;
    }

    public void giggle() {
        System.out.println("[" + getName() + "] хихикает.");
    }

    @Override
    public void playRole(World world) {
        if (believes("Карлсон")) {
            musicOn = false;
            giggle();
            speak("Какой смешной!");
            mood = Mood.JOYFUL;
        } else {
            doubt("Карлсон");
            speak("Я ничего не видела.");
        }
    }

    @Override
    public String state() {
        return mood.caption() + ", " + age + " лет" + (musicOn ? ", играет музыка" : "");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Betan betan = (Betan) o;
        return getName().equals(betan.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName());
    }

    @Override
    public String toString() {
        return "Betan{" + getName() + ", " + state() + "}";
    }
}
