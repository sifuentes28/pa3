
public class Invoice {

    // ===== ATTRIBUTES =====
    private int invoiceId;
    private Customer customer;
    private Event event;
    private String ticketType;
    private int quantity;
    private double subtotal;
    private double fees;
    private double total;

    // ===== CONSTRUCTOR =====
    public Invoice(int invoiceId, Customer customer, Event event, String ticketType, int quantity, double subtotal) {
        this.invoiceId = invoiceId;
        this.event = event;
        this.ticketType = ticketType;
        this.quantity = quantity;
        this.customer = customer;

        this.subtotal = subtotal;
        this.fees = subtotal * 0.10;
        this.total = subtotal + fees;

        // link invoice to customer
        customer.getInvoices().add(this);
    }

    // ===== GETTERS =====
    public int getInvoiceId() {
        return invoiceId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Event getEvent() {
        return event;
    }

    public String getTicketType() {
        return ticketType;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getFees() {
        return fees;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Invoice ID: " + invoiceId
                + ", Customer: " + customer.getFirstName() + " " + customer.getLastName()
                + ", Event: " + event.getName()
                + ", Ticket Type: " + ticketType
                + ", Quantity: " + quantity
                + ", Subtotal: $" + subtotal
                + ", Fees: $" + fees
                + ", Total: $" + total;
    }
}
