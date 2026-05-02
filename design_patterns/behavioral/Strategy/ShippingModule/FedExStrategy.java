package ShippingModule;
public class FedExStrategy implements ShippingStrategy{
    private double rate = 2.0;
    
    @Override
    public double calculateShippingCost(double weight) {
        return weight * rate;
    }
}
