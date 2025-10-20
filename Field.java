
public class Field extends Venue {

    public Field(String name, int pctSeatsUnavailable, String venueType, int capacity, double cost) {
        super(name, pctSeatsUnavailable, venueType, capacity, cost);
    }

    @Override
    public String toString() {
        return "Venue: " + getName() + " (Field), Capacity: " + getCapacity()
                + ", Seats Unavailable: " + getPctSeatsUnavailable() + "%, Cost: $" + getCost();
    }
}
