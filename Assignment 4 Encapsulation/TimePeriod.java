//A program showing the time period class
//Siyabonga Ground
//17 August 2024


public class TimePeriod {
    private Duration lowerBound;
    private Duration upperBound;

    public TimePeriod(Duration lowerBound, Duration upperBound) {
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }

    public Duration lowerBound() {
        return this.lowerBound;
    }

    public Duration upperBound() {
        return this.upperBound;
    }

    public boolean includes(Duration duration) {
        return duration.compareTo(lowerBound) >= 0 && duration.compareTo(upperBound) < 0;
    }

    public boolean precedes(TimePeriod other) {
        return this.upperBound.compareTo(other.lowerBound()) <= 0;
    }

    public boolean adjacent(TimePeriod other) {
        return this.upperBound.compareTo(other.lowerBound()) == 0 ||
               this.lowerBound.compareTo(other.upperBound()) == 0;
    }

    @Override
    public String toString() {
        //using the format method to get a proper string representation for lower and upper bounds
        String lowerBoundString = Duration.format(this.lowerBound, "minute");
        String upperBoundString = Duration.format(this.upperBound, "minute");

        return String.format("[%s .. %s]", lowerBoundString, upperBoundString);
    }
}
