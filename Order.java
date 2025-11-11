package Fig4;

public class Order {
    private final String orderId;
    private final double weight;
    private final Shipping shipping;

    public Order(String orderId, double weight, Shipping shipping) {
        this.orderId = orderId;
        this.weight = weight;
        this.shipping = shipping;
    }

    public void processOrder() {
        System.out.println("\n=== Processing Order ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Shipping Type: " + shipping.getType());
        System.out.println("Shipping Cost: $" + shipping.calculateCost(weight));
        System.out.println("Order processed successfully!");
    }
}

