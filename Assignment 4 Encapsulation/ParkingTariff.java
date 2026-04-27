//A program showing the Parking Tariff class with a time period and a cost
//Siyabonga Ground
//17 August 2024


public class ParkingTariff {
    public Money cost;              // Cost associated with the parking tariff
    public TimePeriod timePeriod;   // Time period of the parking tariff

    // Default constructor
    public ParkingTariff() {}

    // Constructor with time period and cost
    public ParkingTariff(TimePeriod timePeriod, Money cost) {
        this.timePeriod = timePeriod;
        this.cost = cost;
    }

    // Checks if the duration falls within the tariff's time period
    public boolean containsDuration(Duration duration) {
        return timePeriod.includes(duration);
    }

    // Gets the cost of the tariff
    public Money getCost() {
        return cost;
    }

    // Gets the time period of the tariff
    public TimePeriod getTimePeriod() {
        return timePeriod;
    }

    // Checks if the time period is directly followed by another
    public boolean isDirectlyFollowedBy(TimePeriod other) {
        return timePeriod.precedes(other) && timePeriod.adjacent(other);
    }

    // Sets the cost of the tariff
    public void setMoney(Money cost) {
        this.cost = cost;
    }

    // Sets the time period of the tariff
    public void setTimePeriod(TimePeriod time) {
        this.timePeriod = time;
    }

    // Returns a string representation of the parking tariff
    @Override
    public String toString() {
        return timePeriod.toString() + " : " + cost.toString();
    }
}

