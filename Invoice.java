
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Invoice {

    private final int invoiceId;
    private final String customerUsername;
    private final Event eventPurchased;
    private final double price;
    private final LocalDateTime timestamp;

    public Invoice(int invoiceId, String customerUsername, Event eventPurchased, double price) {
        this.invoiceId = invoiceId;
        this.customerUsername = customerUsername;
        this.eventPurchased = eventPurchased;
        this.price = price;
        this.timestamp = LocalDateTime.now(); // set once on creation
    }

    // no setters since we will only create the object once and not change anything 
    public int getInvoiceId() {
        return invoiceId;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public Event getEventPurchased() {
        return eventPurchased;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String printInvoice() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return "Invoice ID: " + invoiceId
                + ", Customer: " + customerUsername
                + ", Event: " + eventPurchased.getName()
                + ", Price: $" + price
                + ", Date/Time: " + timestamp.format(formatter);
    }
}
