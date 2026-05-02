package ShippingModule;

public interface ShippingStrategy {
    double calculateShippingCost(double weight);
}

// If we want to make our interface only package level private then  we have to use abstract class instead
