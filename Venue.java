
public abstract class Venue {

    private String venueName;
    private int pctSeatsUnavailable;
    private String venueType;
    private int capacity;

    public Venue(String venueName, int pctSeatsUnavailable, String venueType, int capacity) {
        this.venueName = venueName;
        this.pctSeatsUnavailable = pctSeatsUnavailable;
        this.venueType = venueType;
        this.capacity = capacity;
    }

    // ===== Getters =====
    public String getName() {
        return venueName;
    }

    public int getPctSeatsUnavailable() {
        return pctSeatsUnavailable;
    }

    public String getVenueType() {
        return venueType;
    }

    public int getCapacity() {
        return capacity;
    }

    // ===== Setters =====
    public void setName(String venueName) {
        this.venueName = venueName;
    }

    public void setPctSeatsUnavailable(int pctSeatsUnavailable) {
        this.pctSeatsUnavailable = pctSeatsUnavailable;
    }

    public void setVenueType(String venueType) {
        this.venueType = venueType;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    // ===== Shared printInfo (can be overridden by child classes) =====
    public String printInfo() {
        return "Venue Name: " + venueName
                + ", Type: " + venueType
                + ", Capacity: " + capacity
                + ", % Seats Unavailable: " + pctSeatsUnavailable;
    }
}
