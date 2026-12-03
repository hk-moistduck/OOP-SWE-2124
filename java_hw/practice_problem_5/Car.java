public class Car {
    
    private String owner;
    private String brandName;
    private String serialNumber;
    private double fuelLevel;
    private boolean isRunning;

    public Car(String owner, String brandName, String serialNumber, double fuelLevel){
        this.owner = owner;
        this.brandName = brandName;
        this.serialNumber = serialNumber;
        this.fuelLevel = fuelLevel;
        this.isRunning = false;
    }

    public void start(){
        if(fuelLevel > 0){
            isRunning = true;
            System.out.println("car started");
        }
        else{
            System.out.println("not enough fuel");
        }
    }

    public void stop(){
        isRunning = false;
        System.out.println("car stopped");
    }

    public void checkFuel(){
        System.out.println("Current fuel level: " + fuelLevel);
    }

    public static void main(String[] args) {
        Car car = new Car("kabir", "bmw", "006", 100);
        car.start();
        car.checkFuel();
        car.stop();
    }
}