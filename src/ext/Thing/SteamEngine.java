import java.util.Objects;

public class SteamEngine extends Thing implements Startable {
    private boolean running;
    private int pressure;
    private boolean broken;

    public SteamEngine(String name) {
        super(name, Place.ROOM, 12, false);
        this.running = false;
        this.pressure = 0;
        this.broken = false;
    }

    public boolean isBroken() {
        return broken;
    }

    public void setBroken(boolean broken) {
        this.broken = broken;
    }

    public int getPressure() {
        return pressure;
    }

    @Override
    public void start() {
        if (broken) {
            throw new SteamEngineBrokenException(pressure);
        }
        running = true;
        heatUp();
        System.out.println("[" + getName() + "] шипит и работает");
    }

    @Override
    public void stop() {
        running = false;
        pressure = 0;
        System.out.println("[" + getName() + "] останавливается");
    }

    @Override
    public boolean isRunning() {
        return running;
    }

    public void heatUp() {
        pressure = Math.min(pressure + 1, 10);
    }

    @Override
    public String state() {
        String condition = broken ? "сломана" : (running ? "работает" : "стоит");
        return condition + ", давление " + pressure;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SteamEngine engine = (SteamEngine) o;
        return getName().equals(engine.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), getName());
    }

    @Override
    public String toString() {
        return "SteamEngine{" + getName() + ", " + state() + "}";
    }
}
