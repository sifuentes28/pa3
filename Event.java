
public abstract class Event {

    // ===== ATTRIBUTES =====
    private int eventId;
    private String eventType;
    private String name;
    private String date;   // format: YYYY-MM-DD
    private String time;   // format: HH:MM AM/PM

    private double vipPrice;
    private double goldPrice;
    private double silverPrice;
    private double bronzePrice;
    private double generalAdmissionPrice;

    private double cost;

    private int vipPct;
    private int goldPct;
    private int silverPct;
    private int bronzePct;
    private int generalPct;
    private int reservedExtraPct;

    private boolean fireworksPlanned;
    private double fireworksCost;

    private Venue venue;

    // ===== CONSTRUCTOR =====
    public Event(int eventId, String eventType, String name, String date, String time,
            double vipPrice, double goldPrice, double silverPrice, double bronzePrice, double generalAdmissionPrice,
            double cost,
            int vipPct, int goldPct, int silverPct, int bronzePct, int generalPct, int reservedExtraPct,
            Venue venue, boolean fireworksPlanned, double fireworksCost) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.name = name;
        this.date = date;
        this.time = time;
        this.vipPrice = vipPrice;
        this.goldPrice = goldPrice;
        this.silverPrice = silverPrice;
        this.bronzePrice = bronzePrice;
        this.generalAdmissionPrice = generalAdmissionPrice;
        this.cost = cost;
        this.vipPct = vipPct;
        this.goldPct = goldPct;
        this.silverPct = silverPct;
        this.bronzePct = bronzePct;
        this.generalPct = generalPct;
        this.reservedExtraPct = reservedExtraPct;
        this.venue = venue;
        this.fireworksPlanned = fireworksPlanned;
        this.fireworksCost = fireworksCost;
    }

    // ===== GETTERS & SETTERS =====
    public int getEventId() {
        return eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public double getVipPrice() {
        return vipPrice;
    }

    public double getGoldPrice() {
        return goldPrice;
    }

    public double getSilverPrice() {
        return silverPrice;
    }

    public double getBronzePrice() {
        return bronzePrice;
    }

    public double getGeneralAdmissionPrice() {
        return generalAdmissionPrice;
    }

    public double getCost() {
        return cost;
    }

    public int getVipPct() {
        return vipPct;
    }

    public int getGoldPct() {
        return goldPct;
    }

    public int getSilverPct() {
        return silverPct;
    }

    public int getBronzePct() {
        return bronzePct;
    }

    public int getGeneralPct() {
        return generalPct;
    }

    public int getReservedExtraPct() {
        return reservedExtraPct;
    }

    public boolean getFireworksPlanned() {
        return fireworksPlanned;
    }

    public double getFireworksCost() {
        return fireworksCost;
    }

    public Venue getVenue() {
        return venue;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setVipPrice(double vipPrice) {
        this.vipPrice = vipPrice;
    }

    public void setGoldPrice(double goldPrice) {
        this.goldPrice = goldPrice;
    }

    public void setSilverPrice(double silverPrice) {
        this.silverPrice = silverPrice;
    }

    public void setBronzePrice(double bronzePrice) {
        this.bronzePrice = bronzePrice;
    }

    public void setGeneralAdmissionPrice(double generalAdmissionPrice) {
        this.generalAdmissionPrice = generalAdmissionPrice;
    }

    // ===== METHODS =====
    public double getTicketPrice(String type) throws InvalidTicketTypeException {
        switch (type.toLowerCase()) {
            case "vip":
                return vipPrice;
            case "gold":
                return goldPrice;
            case "silver":
                return silverPrice;
            case "bronze":
                return bronzePrice;
            case "ga":
            case "general":
            case "general admission":
                return generalAdmissionPrice;
            default:
                throw new InvalidTicketTypeException("Invalid ticket type: " + type);
        }
    }

    // Calculate maximum available tickets by type
    public int getMaxTicketsForType(String type) throws InvalidTicketTypeException {
        int capacity = venue.getCapacity();
        switch (type.toLowerCase()) {
            case "vip":
                return (capacity * vipPct) / 100;
            case "gold":
                return (capacity * goldPct) / 100;
            case "silver":
                return (capacity * silverPct) / 100;
            case "bronze":
                return (capacity * bronzePct) / 100;
            case "ga":
            case "general":
            case "general admission":
                return (capacity * generalPct) / 100;
            default:
                throw new InvalidTicketTypeException("Invalid ticket type: " + type);
        }
    }

    // Check availability before purchase
    public void validateTicketAvailability(String type, int requested)
            throws InvalidTicketQuantityException, InvalidTicketTypeException {
        int maxAllowed = getMaxTicketsForType(type);
        if (requested > maxAllowed) {
            throw new InvalidTicketQuantityException("Only " + maxAllowed + " " + type + " tickets available.");
        }
    }

    @Override
    public String toString() {
        String fireworksInfo = fireworksPlanned
                ? "Fireworks: Yes ($" + fireworksCost + ")"
                : "Fireworks: No";

        return "Event ID: " + eventId
                + ", Type: " + eventType
                + ", Name: " + name
                + ", Date: " + date
                + ", Time: " + time
                + ", Venue: " + venue.getName() + " (" + venue.getVenueType() + ")"
                + ", " + fireworksInfo;
    }
}
