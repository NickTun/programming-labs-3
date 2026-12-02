public abstract class Sibling extends Person {
    protected int age;
    protected boolean atHome;

    protected Sibling(String name, int age, boolean atHome) {
        super(name, Place.ROOM, Mood.CALM);
        this.age = age;
        this.atHome = atHome;
    }

    public int getAge() {
        return age;
    }

    public boolean isAtHome() {
        return atHome;
    }

    public void tease(Person person) {
        System.out.println("[" + getName() + "] дразнит " + person.getName() + ".");
        person.setMood(Mood.ANNOYED);
    }
}
