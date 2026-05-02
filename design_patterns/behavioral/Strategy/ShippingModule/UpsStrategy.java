package ShippingModule;
public class UpsStrategy implements ShippingStrategy{
    private double rate = 1.5;
    @Override
    public double calculateShippingCost(double weight) {
        return weight * rate;
    }
}


// class dhl implements Carrier{

//     @Override
//     public double calculateShippingCost(double weight) {
//         return weight * 2.5;
//     }
// }

// class fedx implements Carrier{

//     @Override
//     public double calculateShippingCost(double weight) {
//         return weight * 2.0;
//     }
// }
