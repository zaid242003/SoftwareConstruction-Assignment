package Fig4;

public class GroundShipping implements Shipping {

    @Override
    public double calculateCost(double weight) {
        return 5.0 + (1.5 * weight);
    }

    @Override
    public String getType() {
        return "Ground Shipping";
    }
}

