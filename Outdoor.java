
public class Outdoor extends Venue {

    public Outdoor(String name, int pctSeatsUnavailable, String venueType, int capacity, double cost) {
        super(name, pctSeatsUnavailable, venueType, capacity, cost);
    }

    @Override
    public String toString() {
        return "Venue: " + getName() + " (Outdoor), Capacity: " + getCapacity()
                + ", Seats Unavailable: " + getPctSeatsUnavailable() + "%, Cost: $" + getCost();
    }
}
