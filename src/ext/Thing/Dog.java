import java.util.Objects;

public class Dog extends Thing {
    private String breed;
    private int age;

    public Dog(String name, String breed) {
        super(name, Place.ROOM, 15, true);
        this.breed = breed;
        this.age = 1;
    }

    public String getBreed() {
        return breed;
    }

    public int getAge() {
        return age;
    }

    public void bark() {
        System.out.println("[" + getName() + "] гав!");
    }

    public void wagTail() {
        System.out.println("[" + getName() + "] виляет хвостом");
    }

    @Override
    public String state() {
        return breed + ", " + age + " год";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Dog dog = (Dog) o;
        return getName().equals(dog.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName());
    }

    @Override
    public String toString() {
        return "Dog{" + getName() + ", " + state() + "}";
    }
}
