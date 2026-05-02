package ShippingModule;

public class Main {
    public static void main(String[] args) {
        double weight = 10;
        ShippingStrategy strategy;
        
        strategy = new UpsStrategy();
        ShippingService shippingService = new ShippingService(strategy);
        double cost = shippingService.calculateShippingCost(weight);
        System.out.println("Shipping cost using " + strategy.getClass().getSimpleName() + " = " + cost);


        //now changing strategy to FedEx
        strategy = new FedExStrategy();
        shippingService.setStrategy(strategy);
        cost = shippingService.calculateShippingCost(weight);
        System.out.println("Shipping cost using " + strategy.getClass().getSimpleName() + " = " + cost);
        
    }

}
