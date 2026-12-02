public interface Observer {
    void observe(Entity entity) throws EntityNotVisibleException;

    boolean believes(String who);
}
