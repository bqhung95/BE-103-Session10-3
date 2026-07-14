public class Computer {
    public double calculatePrice(double basePrice){
        return basePrice;
    }

    double calculatePrice(double basePrice,double tax){
        return basePrice + tax;
    }

    double calculatePrice(double basePrice,double tax,double discount){
        return basePrice + tax + discount;
    }

}
