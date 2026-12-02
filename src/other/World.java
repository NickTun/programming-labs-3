import java.util.ArrayList;
import java.util.Random;

public class World {
    private ArrayList<Person> cast;
    private Room room;
    private Random random;
    private int round;

    public World(long seed) {
        this.cast = new ArrayList<>();
        this.random = new Random(seed * 0x9E3779B97F4A7C15L);
        this.room = new Room("комната Малыша");
        this.round = 0;
    }

    public Room getRoom() {
        return room;
    }

    public Random getRandom() {
        return random;
    }

    public ArrayList<Person> getCast() {
        return cast;
    }

    public void add(Person person) {
        cast.add(person);
    }

    public Person find(String name) {
        for (Person person : cast) {
            if (person.getName().equals(name)) {
                return person;
            }
        }
        return null;
    }

    public void log(String text) {
        System.out.println("   " + text);
    }

    class WindowEvent {
        void gust() {
            if (!room.isWindowOpen() && random.nextDouble() < 0.5) {
                log("ветер распахивает окно");
                room.openWindow();
            }
        }
    }

    public void play() {
        System.out.println("=== Малыш и Карлсон ===");

        if (random.nextDouble() < 0.7) {
            room.openWindow();
        }
        log("окно " + (room.isWindowOpen() ? "открыто" : "закрыто") + ", температура " + room.getTemperature());

        SteamEngine engine = new SteamEngine("паровая машина");
        engine.setBroken(random.nextDouble() < 0.15);
        room.put(engine);

        Malysh malysh = new Malysh("Малыш", 60 + random.nextInt(41));
        add(malysh);

        Karlsson karlsson = new Karlsson("Карлсон");
        karlsson.setHunger(20 + random.nextInt(61));
        if (random.nextDouble() < 0.2) {
            karlsson.jam();
        }
        add(karlsson);

        Mother mother = null;
        if (random.nextDouble() < 0.7) {
            mother = new Mother("Мама", random.nextBoolean());
            add(mother);
        }
        if (random.nextDouble() < 0.6) {
            add(new Father("Папа"));
        }
        if (random.nextDouble() < 0.5) {
            add(new Bosse("Боссе"));
        }
        if (random.nextDouble() < 0.5) {
            add(new Betan("Бетан"));
        }

        scene("Малыш один");
        malysh.playRole(this);
        try {
            engine.start();
        } catch (SteamEngineBrokenException broken) {
            System.out.println(broken.getMessage());
        }

        scene("Карлсон");
        boolean arrived = false;
        try {
            if (!room.isWindowOpen()) {
                new WindowEvent().gust();
            }
            if (room.isWindowOpen()) {
                karlsson.playRole(this);
                arrived = true;
            } else {
                class Knock {
                    void knock() {
                        System.out.println("[окно] кто-то стучит по стеклу, но Малыш не слышит");
                    }
                }
                new Knock().knock();
            }
        } catch (PropellerJammedException jammed) {
            System.out.println(jammed.getMessage());
            log("Карлсон так и не прилетел");
        }

        if (!arrived) {
            malysh.setMood(Mood.LONELY);
            malysh.speak("Он так и не дождался Карлсона.");
        } else {
            if (karlsson.getHunger() < 35 && random.nextDouble() < 0.6) {
                karlsson.flyTo(Place.KITCHEN);
                karlsson.hide();
                System.out.println("[Карлсон] Что-то я проголодался...");
            }
            scene("Проверка");
            prove(malysh, karlsson, mother);
        }

        System.out.println();
        System.out.println("Итог: " + malysh);
        System.out.println("Итог: " + karlsson);
    }

    private void prove(Malysh malysh, Karlsson karlsson, Mother mother) {
        ArrayList<Person> witnesses = new ArrayList<>();
        for (Person person : cast) {
            if (person instanceof Malysh || person instanceof Karlsson) {
                continue;
            }
            if (person.getPlace() == Place.ROOM) {
                witnesses.add(person);
            }
        }

        if (witnesses.isEmpty()) {
            System.out.println("[Малыш] Жаль, что никого нет дома...");
            malysh.setMood(Mood.LONELY);
            return;
        }

        System.out.print("[Малыш] показывает " + karlsson.getName() + ": ");
        for (Person witness : witnesses) {
            System.out.print(witness.getName() + " ");
        }
        System.out.println();

        try {
            malysh.showTo(karlsson, witnesses.toArray(new Person[0]));
            for (Person witness : witnesses) {
                witness.playRole(this);
            }
            epilogue(malysh, mother);
        } catch (EntityNotVisibleException notVisible) {
            System.out.println(notVisible.getMessage());
            for (Person witness : witnesses) {
                witness.doubt(karlsson.getName());
                System.out.println("[" + witness.getName() + "] Тебе показалось, Малыш.");
            }
            malysh.setMood(Mood.SAD);
            malysh.speak("Но он же только что был здесь...");
        }
    }

    private void epilogue(Malysh malysh, Mother mother) {
        malysh.speak("Теперь, когда вы знаете, что Карлсон есть, можно мне собаку?");
        boolean allowed = mother != null
                && mother.believes("Карлсон")
                && random.nextDouble() < 0.5
                && mother.allowDog();
        if (allowed) {
            Dog dog = new Dog("собака", "двортерьер");
            room.put(dog);
            dog.bark();
            dog.wagTail();
            malysh.setMood(Mood.JOYFUL);
            malysh.setLonely(false);
            System.out.println("[Малыш] Ура! Теперь у меня есть собака!");
        } else {
            malysh.speak("Ладно, я подожду.");
            malysh.setMood(Mood.CALM);
        }
    }

    private void scene(String title) {
        round++;
        System.out.println();
        System.out.println("--- сцена " + round + ": " + title + " ---");
    }
}
