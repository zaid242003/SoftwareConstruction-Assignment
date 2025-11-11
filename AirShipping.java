package Fig4;

public class AirShipping implements Shipping {

    @Override
    public double calculateCost(double weight) {
        return 10.0 + (3.0 * weight); 
    }

    @Override
    public String getType() {
        return "Air Shipping";
    }
}

