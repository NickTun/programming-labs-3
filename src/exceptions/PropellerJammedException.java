public class PropellerJammedException extends RuntimeException {
    private final String owner;

    public PropellerJammedException(String owner) {
        this.owner = owner;
    }

    @Override
    public String getMessage() {
        return owner + ": пропеллер заклинило";
    }
}
