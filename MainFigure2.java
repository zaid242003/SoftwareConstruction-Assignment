package Fig2;

public class MainFigure2 {
    public static void main(String[] args) {
        System.out.println("=== Figure 2: Transport Composition Example ===");

        Engine engine = new CombustionEngine();
        Driver driver = new Robot();

        Transport transport = new Transport(engine, driver);
        transport.deliver("New York", "Electronic Equipment");
    }
}

