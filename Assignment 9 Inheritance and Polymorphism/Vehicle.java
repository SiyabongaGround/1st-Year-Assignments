//A prograam showing the vehicle class
//Siyabonga Ground
//18 October 2024

public class Vehicle {
    private int cylinderCount;
    private String manufacturer;
    private Student vehicleOwner;

    public Vehicle(int cylinderCount, String manufacturer, Student vehicleOwner) {
        this.cylinderCount = cylinderCount;
        this.manufacturer = manufacturer;
        this.vehicleOwner = vehicleOwner;
    }

    public Vehicle(Vehicle other) {
        this.cylinderCount = other.cylinderCount;
        this.manufacturer = other.manufacturer;
        this.vehicleOwner = new Student(other.vehicleOwner);
    }


    @Override
    public String toString() {
        return manufacturer + ", " + cylinderCount + " cylinders, owned by " + vehicleOwner.getName() +
               ", a " + vehicleOwner.getAge() + "-year old " + vehicleOwner.getGender() +
               " studying " + vehicleOwner.getProgramOfStudy() +
               " at " + vehicleOwner.getNameOfInstitution() + ". " +
               vehicleOwner.getName() + " likes " + vehicleOwner.getHobbies() + ".";
    }
}

