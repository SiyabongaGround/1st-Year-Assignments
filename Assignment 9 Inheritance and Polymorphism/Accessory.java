//A program showing the Accessory class
//Siyabonga Ground
//16 October 2024

class Accessory extends Question1 {
    public Accessory(String serialNumber, String manufacturer, String colour) {
        this.serialNumber = serialNumber;
        this.manufacturer = manufacturer;
        this.colour = colour;
    }

    @Override
    public String toString() {
        return "Accessories: " + serialNumber + ", " + manufacturer + ", " + colour;
    }
}