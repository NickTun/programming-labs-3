public class SteamEngineBrokenException extends RuntimeException {
    private final int pressure;

    public SteamEngineBrokenException(int pressure) {
        this.pressure = pressure;
    }

    @Override
    public String getMessage() {
        return "паровая машина сломана, давление " + pressure;
    }
}
