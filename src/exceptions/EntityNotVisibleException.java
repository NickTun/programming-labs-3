public class EntityNotVisibleException extends Exception {
    private final String observer;
    private final String entity;

    public EntityNotVisibleException(String observer, String entity) {
        this.observer = observer;
        this.entity = entity;
    }

    @Override
    public String getMessage() {
        return observer + " не видит " + entity + ": объект исчез";
    }
}
