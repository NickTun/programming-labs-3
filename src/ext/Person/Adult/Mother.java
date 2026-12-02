import java.util.Objects;

public class Mother extends Adult {
    private boolean strict;

    public Mother(String name, boolean strict) {
        super(name, Mood.CALM, 80);
        this.strict = strict;
    }

    public boolean isStrict() {
        return strict;
    }

    public boolean allowDog() {
        if (strict) {
            speak("Собаку? Нет, только не сейчас.");
            return false;
        }
        speak("Ну что ж, собаке мы, пожалуй, согласны.");
        busy = false;
        return true;
    }

    @Override
    public void playRole(World world) {
        if (believes("Карлсон")) {
            confirm(world.find("Карлсон"));
        } else {
            doubt("Карлсон");
            speak("Малыш, тебе показалось.");
            mood = Mood.CALM;
        }
    }

    @Override
    public String state() {
        return mood.caption() + (strict ? ", строгая" : ", добрая");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Mother mother = (Mother) o;
        return getName().equals(mother.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName());
    }

    @Override
    public String toString() {
        return "Mother{" + getName() + ", " + state() + "}";
    }
}
