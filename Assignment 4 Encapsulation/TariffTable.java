//A progam of the tariff table
//Siyabonga Ground
//27 August 2024

public class TariffTable {
    private final ParkingTariff[] parkingTariffs;
    private int nextFree;

    public TariffTable(int maxSize) {
        this.parkingTariffs = new ParkingTariff[maxSize];
        this.nextFree = 0;
    }

    public void addTariff(TimePeriod period, Money tariff) {
        if (nextFree == 0 || isPeriodAdjacent(period)) {
            parkingTariffs[nextFree++] = new ParkingTariff(period, tariff);
        } else {
            throw new IllegalArgumentException("Tariff periods must be adjacent.");
        }
    }

    public Money getTariff(Duration duration) {
        for (ParkingTariff tariff : parkingTariffs) {
            if (tariff != null && tariff.containsDuration(duration)) {
                return tariff.getCost();
            }
        }
        return null; //no matching tariff found
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < nextFree; i++) {
            result.append(parkingTariffs[i]).append("\n");
        }
        return result.toString().trim();
    }

    private boolean isPeriodAdjacent(TimePeriod period) {
        return parkingTariffs[nextFree - 1].isDirectlyFollowedBy(period);
    }
}
