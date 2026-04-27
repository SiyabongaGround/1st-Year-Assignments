//A program showing the car class that extends vehicle
//Siyabonga Ground
//17 October 2024

public class Car extends Vehicle {
    private int seatingCapacity;
    private double weight;

    public Car(int cylinderCount, String manufacturer, Student vehicleOwner, int seatingCapacity, double weight) {
        super(cylinderCount, manufacturer, vehicleOwner);
        this.seatingCapacity = seatingCapacity;
        this.weight = weight;
    }
    
    public Car(Car other) {
      super(other);
      this.seatingCapacity = other.seatingCapacity;
      this.weight = other.weight;   
   }


    @Override
    public String toString() {
        return super.toString() + "\nThe car is a " + seatingCapacity + "-seater weighing " + weight + " kg";
    }
}
