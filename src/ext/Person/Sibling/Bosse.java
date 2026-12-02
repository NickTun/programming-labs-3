import java.util.Objects;

public class Bosse extends Sibling {
    private int grade;

    public Bosse(String name) {
        super(name, 15, true);
        this.grade = 9;
    }

    public int getGrade() {
        return grade;
    }

    public void whistle() {
        System.out.println("[" + getName() + "] присвистывает.");
    }

    @Override
    public void playRole(World world) {
        if (believes("Карлсон")) {
            whistle();
            speak("Ничего себе! Значит, он правда есть.");
            mood = Mood.SURPRISED;
        } else {
            doubt("Карлсон");
            speak("Малыш, ты всё выдумал.");
        }
    }

    @Override
    public String state() {
        return mood.caption() + ", " + age + " лет, " + grade + " класс";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Bosse bosse = (Bosse) o;
        return getName().equals(bosse.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName());
    }

    @Override
    public String toString() {
        return "Bosse{" + getName() + ", " + state() + "}";
    }
}
