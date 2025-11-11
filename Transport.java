package Fig2;

public class Transport {
    private final Engine engine;
    private final Driver driver;

    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }

    public void deliver(String destination, String cargo) {
        System.out.println("\n=== Delivery Process ===");
        engine.start();
        driver.drive();
        System.out.println("Delivering '" + cargo + "' to " + destination + ".");
        System.out.println("Delivery completed successfully!");
    }
}

