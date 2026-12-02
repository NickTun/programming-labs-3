public class Main {
    public static void main(String[] args) {
        long seed = args.length > 0 ? Long.parseLong(args[0]) : System.currentTimeMillis();
        System.out.println("seed = " + seed);

        Flyable noise = new Flyable() {
            @Override
            public void takeOff() {
                System.out.println("[крыша] что-то жужжит и поднимается в воздух");
            }

            @Override
            public void flyTo(Place place) {
                System.out.println("[крыша] жужжание удаляется в сторону: " + place.caption());
            }

            @Override
            public void land() {
                System.out.println("[крыша] жужжание стихает");
            }

            @Override
            public boolean isFlying() {
                return true;
            }
        };

        noise.takeOff();
        noise.land();

        World world = new World(seed);
        world.play();
    }
}
