package ShippingModule;

public class ShippingService {
    private ShippingStrategy strategy;


    public ShippingService(ShippingStrategy strategy){
        this.strategy = strategy;
    }

    public void setStrategy(ShippingStrategy strategy){
        this.strategy = strategy;
    }

    public double calculateShippingCost(double weight){
        return this.strategy.calculateShippingCost(weight);
    }
    

}
