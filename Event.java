
public abstract class Event {

    // ===== Common Event Attributes =====
    private int eventId;
    private String eventType;
    private String name;
    private String date;
    private String time;

    // ===== Ticket Prices =====
    private double vipPrice;
    private double goldPrice;
    private double silverPrice;
    private double bronzePrice;
    private double generalAdmissionPrice;

    // ===== Venue (composition) =====
    private Venue venue;

    // ===== Cost & Ticket distribution =====
    private double cost;
    private int vipPct;
    private int goldPct;
    private int silverPct;
    private int bronzePct;
    private int generalPct;
    private int reservedExtraPct;

    // ===== Fireworks (optional) =====
    private boolean fireworksPlanned;
    private double fireworksCost;

    // ===== Constructor =====
    public Event(int eventId, String eventType, String name, String date, String time,
            double vipPrice, double goldPrice, double silverPrice, double bronzePrice,
            double generalAdmissionPrice, double cost,
            int vipPct, int goldPct, int silverPct, int bronzePct,
            int generalPct, int reservedExtraPct,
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

    // ===== Getters =====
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

    public Venue getVenue() {
        return venue;
    }

    public boolean isFireworksPlanned() {
        return fireworksPlanned;
    }

    public double getFireworksCost() {
        return fireworksCost;
    }

    // ===== Setters =====
    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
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

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void setVipPct(int vipPct) {
        this.vipPct = vipPct;
    }

    public void setGoldPct(int goldPct) {
        this.goldPct = goldPct;
    }

    public void setSilverPct(int silverPct) {
        this.silverPct = silverPct;
    }

    public void setBronzePct(int bronzePct) {
        this.bronzePct = bronzePct;
    }

    public void setGeneralPct(int generalPct) {
        this.generalPct = generalPct;
    }

    public void setReservedExtraPct(int reservedExtraPct) {
        this.reservedExtraPct = reservedExtraPct;
    }

    public void setVenue(Venue venue) {
        this.venue = venue;
    }

    public void setFireworksPlanned(boolean fireworksPlanned) {
        this.fireworksPlanned = fireworksPlanned;
    }

    public void setFireworksCost(double fireworksCost) {
        this.fireworksCost = fireworksCost;
    }

    // ===== Shared printInfo for all childs =====
    public String printInfo() {
        String info = "Event ID: " + eventId
                + ", Type: " + eventType
                + ", Name: " + name
                + ", Date: " + date
                + ", Time: " + time
                + ", VIP: " + vipPrice
                + ", Gold: " + goldPrice
                + ", Silver: " + silverPrice
                + ", Bronze: " + bronzePrice
                + ", General: " + generalAdmissionPrice
                + ", Venue: " + venue.getName()
                + ", Cost: " + cost;

        if (fireworksPlanned) {
            info += ", Fireworks Planned: Yes, Fireworks Cost: " + fireworksCost;
        } else {
            info += ", Fireworks Planned: No";
        }

        return info;
    }
}
