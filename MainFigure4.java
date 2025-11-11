package Fig4;

public class MainFigure4 {
    public static void main(String[] args) {
        System.out.println("=== Figure 4: Order & Shipping (Open/Closed Principle) ===");

        Shipping ground = new GroundShipping();
        Shipping air = new AirShipping();

        Order order1 = new Order("ORD001", 8.5, ground);
        Order order2 = new Order("ORD002", 3.0, air);

        order1.processOrder();
        order2.processOrder();
    }
}

