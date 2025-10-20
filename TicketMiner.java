
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TicketMiner {

    // Customers and Admins keyed by username for O(1) login
    private final Map<String, Customer> customers = new LinkedHashMap<>();
    private final Map<String, EventAdmin> admins = new LinkedHashMap<>();

    // Events keyed by eventId for quick search
    private final Map<Integer, Event> events = new LinkedHashMap<>();

    private final List<Invoice> invoices = new ArrayList<>();
    private final FileManager fileManager = new FileManager();
    private final Logger logger = Logger.getInstance();

    // ===== LOAD & SAVE =====
    public void loadData() {
        for (Customer c : fileManager.readCustomers()) {
            customers.put(c.getUsername(), c);   // username is our key
        }
        for (Event e : fileManager.readEvents()) {
            events.put(e.getEventId(), e);       // id is our key
        }
        for (EventAdmin a : fileManager.readAdmins()) {
            admins.put(a.getUsername(), a);      // username is our key
        }
    }

    public void saveData() {
        // Write updated, runtime data to the new PA2 output files
        fileManager.writeCustomers(customers);         //  writes to CustomerListPA2_Output.csv
        fileManager.writeEvents(events, invoices);     //  writes to EventListPA2_Output.csv
        fileManager.writeAdmins(new ArrayList<>(admins.values()));
        fileManager.writeInvoices(invoices);
    }

    // ===== LOGIN =====
    public Customer loginCustomer(String username, String password) {
        Customer c = customers.get(username);
        if (c != null && c.getPassword().equals(password)) {
            logger.log(username, "Customer login successful");
            return c;
        }
        logger.log(username, "Customer login failed");
        return null;
    }

    public EventAdmin loginAdmin(String username, String password) {
        EventAdmin a = admins.get(username);
        if (a != null && a.getPassword().equals(password)) {
            logger.log(username, "Admin login successful");
            return a;
        }
        logger.log(username, "Admin login failed");
        return null;
    }

    // ===== PURCHASE =====
    public Invoice purchase(Customer customer, Event event, String ticketType, int qty)
            throws InvalidTicketQuantityException, InvalidTicketTypeException, InsufficientFundsException {

        if (qty < 1 || qty > 6) {
            throw new InvalidTicketQuantityException("Tickets per transaction must be 1–6.");
        }

        double ticketPrice = event.getTicketPrice(ticketType); // may throw InvalidTicketTypeException
        double subtotal = ticketPrice * qty;

        if (customer.getMoneyAvailable() < subtotal) {
            throw new InsufficientFundsException("Insufficient funds. Required: " + subtotal
                    + ", Available: " + customer.getMoneyAvailable());
        }

        // Let customer update their own state (balance, tickets)
        customer.processPurchase(event, ticketType, qty);

        // Generate unique invoice ID
        int invoiceId = invoices.size() + 1;

        // Create invoice
        Invoice inv = new Invoice(invoiceId, customer, event, ticketType, qty, subtotal);

        // Add to collections
        invoices.add(inv);

        logger.log(customer.getUsername(),
                "Purchased " + qty + " " + ticketType + " tickets for event " + event.getName());

        return inv;
    }

    // ===== GETTERS =====
    public Map<String, Customer> getCustomers() {
        return customers;
    }

    public Map<Integer, Event> getEvents() {
        return events;
    }

    public Map<String, EventAdmin> getAdmins() {
        return admins;
    }

    public List<Invoice> getInvoices() {
        return invoices;
    }

    // ===== add new admin / add new customer =====
    public Customer addCustomer(String first, String last, String username, String password, double balance) {
        int newId = customers.size() + 1;
        Customer c = new Customer(first, last, username, password, newId, balance, 0, false);
        customers.put(username, c);
        return c;
    }

    public EventAdmin addAdmin(String first, String last, String username, String password) {
        int newId = admins.size();
        EventAdmin a = new EventAdmin(first, last, username, password, newId);
        admins.put(username, a);
        return a;
    }

}
