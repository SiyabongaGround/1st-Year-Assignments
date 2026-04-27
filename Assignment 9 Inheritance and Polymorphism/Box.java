//A program showing the Box class
//Siyabonga Ground
//16 October 2024

class Box extends Question1 {
    private int memory;

    public Box(String serialNumber, String manufacturer, String colour, int memory) {
        this.serialNumber = serialNumber;
        this.manufacturer = manufacturer;
        this.colour = colour;
        this.memory = memory;
    }

    @Override
    public String toString() {
        return "Box: " + serialNumber + ", " + manufacturer + ", " + colour + ", " + memory;
    }
}