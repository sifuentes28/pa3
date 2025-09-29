
import java.util.ArrayList;
import java.util.List;

public class Customer extends User {

    private double moneyAvailable;
    private int concertsPurchased;
    private boolean hasMembership;
    private List<Invoice> invoices = new ArrayList<>();

    // ===== CONSTRUCTOR =====
    public Customer(String firstName, String lastName, String username, String password,
            int id, double moneyAvailable, int concertsPurchased, boolean hasMembership) {
        super(firstName, lastName, username, password, id);
        this.moneyAvailable = moneyAvailable;
        this.concertsPurchased = concertsPurchased;
        this.hasMembership = hasMembership;
    }

    // ===== GETTERS & SETTERS =====
    public double getMoneyAvailable() {
        return moneyAvailable;
    }

    public void setMoneyAvailable(double moneyAvailable) {
        this.moneyAvailable = moneyAvailable;
    }

    public int getConcertsPurchased() {
        return concertsPurchased;
    }

    public void setConcertsPurchased(int concertsPurchased) {
        this.concertsPurchased = concertsPurchased;
    }

    public boolean getHasMembership() {
        return hasMembership;
    }

    public void setHasMembership(boolean hasMembership) {
        this.hasMembership = hasMembership;
    }

    public List<Invoice> getInvoices() {
        return invoices;
    }

    // ===== LOGIN overrides parent =====
    @Override
    public boolean login(String username, String password) throws AuthenticationException {
        if (!this.getUsername().equals(username) || !this.getPassword().equals(password)) {
            throw new AuthenticationException("Invalid username or password.");
        }
        return true;
    }

    // ===== PURCHASE PRE-CHECK =====
    // Does not create invoice, only checks and updates balance/tickets.
    public void processPurchase(Event event, String ticketType, int quantity)
            throws InvalidTicketQuantityException, InsufficientFundsException, InvalidTicketTypeException {

        if (quantity < 1 || quantity > 6) {
            throw new InvalidTicketQuantityException("You may purchase 1–6 tickets per transaction.");
        }

        // Check event availability
        event.validateTicketAvailability(ticketType, quantity);

        double ticketPrice = event.getTicketPrice(ticketType); // may throw InvalidTicketTypeException
        double subtotal = ticketPrice * quantity;

        if (moneyAvailable < subtotal) {
            throw new InsufficientFundsException(
                    "Insufficient balance. Required: " + subtotal + ", Available: " + moneyAvailable
            );
        }

        // Deduct balance and update tickets
        moneyAvailable -= subtotal;
        concertsPurchased += quantity;
    }

}
