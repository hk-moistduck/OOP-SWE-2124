public class FastFoodRestaurant extends Restaurant {
    
    @Override 
    public double calculateTotalBill(double foodPrice){
        double tax = foodPrice * 0.15;

        return foodPrice + tax;
    }

    @Override 
    public int estimateDeliveryTime(){
        return 20;
    }
}
