import java.util.Objects;

public class Propeller {
    private boolean jammed;
    private int rpm;

    public Propeller() {
        this.jammed = false;
        this.rpm = 0;
    }

    public boolean spin() {
        if (jammed) {
            return false;
        }
        rpm = 2400;
        return true;
    }

    public void jam() {
        jammed = true;
        rpm = 0;
    }

    public void repair() {
        jammed = false;
        rpm = 0;
    }

    public boolean isJammed() {
        return jammed;
    }

    public int getRpm() {
        return rpm;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Propeller propeller = (Propeller) o;
        return jammed == propeller.jammed && rpm == propeller.rpm;
    }

    @Override
    public int hashCode() {
        return Objects.hash(jammed, rpm);
    }

    @Override
    public String toString() {
        return "Propeller{" + (jammed ? "заклинен" : rpm + " об/мин") + "}";
    }
}
