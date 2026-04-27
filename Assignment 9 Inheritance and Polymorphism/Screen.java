//A program showing the Screen class
//Siyabonga Ground
//16 October 2024

class Screen extends Question1 {
    private int size;

    public Screen(String serialNumber, String manufacturer, String colour, int size) {
        this.serialNumber = serialNumber;
        this.manufacturer = manufacturer;
        this.colour = colour;
        this.size = size;
    }

    @Override
    public String toString() {
        return "Screen: " + serialNumber + ", " + colour + ", " + manufacturer + ", " + size;
    }
}