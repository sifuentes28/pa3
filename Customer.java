
public class Customer extends User {

    private double moneyAvailable;
    private int concertsPurchased;
    private boolean hasMembership;

    public Customer(String firstName, String lastName, String username, String password, int id, double moneyAvailableIn, int concertsPurchasedIn, boolean hasMembershipIn) {
        super(firstName, lastName, username, password, id);
        this.moneyAvailable = moneyAvailableIn;
        this.concertsPurchased = concertsPurchasedIn;
        this.hasMembership = hasMembershipIn;
    }

    public double getMoneyAvailable() {
        return moneyAvailable;
    }

    public void setMoneyAvailable(double moneyAvailableIn) {
        this.moneyAvailable = moneyAvailableIn;
    }

    public int getConcertsPurchased() {
        return concertsPurchased;
    }

    public void setConcertsPurchased(int concertsPurchasedIn) {
        this.concertsPurchased = concertsPurchasedIn;
    }

    public boolean getHasMembership() {
        return hasMembership;
    }

    public void setHasMembership(boolean hasMembershipIn) {
        this.hasMembership = hasMembershipIn;
    }

    public boolean login(String usernameIn, String passwordIn) {
        return true;
    }

    public Invoice purchaseTickets(Event eventIn, int numberOfTickets) {
        return null;
    }

}
