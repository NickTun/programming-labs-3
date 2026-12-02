import java.util.Objects;

public class Father extends Adult {
    private boolean readingPaper;

    public Father(String name) {
        super(name, Mood.CALM, 60);
        this.readingPaper = true;
    }

    public boolean isReadingPaper() {
        return readingPaper;
    }

    public void lowerPaper() {
        readingPaper = false;
        System.out.println("[" + getName() + "] опускает газету.");
    }

    @Override
    public void playRole(World world) {
        lowerPaper();
        if (believes("Карлсон")) {
            confirm(world.find("Карлсон"));
        } else {
            doubt("Карлсон");
            speak("Ничего такого я не вижу.");
        }
    }

    @Override
    public String state() {
        return mood.caption() + (readingPaper ? ", читает газету" : ", смотрит на Малыша");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Father father = (Father) o;
        return getName().equals(father.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName());
    }

    @Override
    public String toString() {
        return "Father{" + getName() + ", " + state() + "}";
    }
}
