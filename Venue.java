
public abstract class Venue {

    // ===== ATTRIBUTES =====
    private String name;
    private int pctSeatsUnavailable;
    private String venueType;
    private int capacity;
    private double cost;

    // ===== CONSTRUCTOR =====
    public Venue(String name, int pctSeatsUnavailable, String venueType, int capacity, double cost) {
        this.name = name;
        this.pctSeatsUnavailable = pctSeatsUnavailable;
        this.venueType = venueType;
        this.capacity = capacity;
        this.cost = cost;
    }

    // ===== GETTERS & SETTERS =====
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPctSeatsUnavailable() {
        return pctSeatsUnavailable;
    }

    public void setPctSeatsUnavailable(int pctSeatsUnavailable) {
        this.pctSeatsUnavailable = pctSeatsUnavailable;
    }

    public String getVenueType() {
        return venueType;
    }

    public void setVenueType(String venueType) {
        this.venueType = venueType;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    @Override
    public String toString() {
        return "Venue: " + name + " (" + venueType + "), Capacity: " + capacity
                + ", Seats Unavailable: " + pctSeatsUnavailable + "%, Cost: $" + cost;
    }
}
