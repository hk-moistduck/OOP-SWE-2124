public class Restaurant {
    
    public double calculateTotalBill(double foodPrice){
        double tax = foodPrice * 0.10;

        return foodPrice + tax;
    }

    public int estimateDeliveryTime(){
        return 40;
    }
}
