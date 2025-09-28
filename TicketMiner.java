
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class TicketMiner {

    private LinkedHashMap<int, Event> events;
    private LinkedHashMap<int, Customer> customers;
    private LinkedHashMap<int, EventAdmin> eventAdmins;
    private FileManager fileManager;
    private LinkedHashMap<int, Invoice> invoices;

    public TicketMiner() {

    }

    public void loadData() {
        this.fileManager = new FileManager();

        this.events = fileManager.readEvents();
        this.customers = fileManager.readCustomers();
        this.eventAdmins = fileManager.readEventAdmins();
        this.invoices = fileManager.readInvoices();

    }

    public LinkedHashMap<int, Event> getEvents() {
        return this.events;
    }

    public LinkedHashMap<int, Customer> getCustomers() {
        return this.customers;
    }

    public LinkedHashMap<int, EventAdmin> getEventAdmins() {
        return this.eventAdmins;
    }

    public LinkedHashMap<int, Invoice> getInvoices() {
        return this.invoices;
    }

    public void addNewCustmer(Customer customerIn) {

        this.customers.put(this.customers.size(), customerIn);

    }

    public void addEventAdmin(EventAdmin adminIn) {

        this.eventAdmins.put(this.eventAdmins.size(), adminIn);

    }

    public void addNewEvent(Event eventIn) {

        this.events.put(this.events.size(), eventIn);

    }

    public void addNewInvoice(Invoice invoiceIn) {

        this.invoices.put(this.invoices.size(), invoiceIn);

    }

    public void saveAllData() {
        saveCustomers();
        saveEventAdmins();
        saveEvents();
        saveInvoices();
    }

    public void saveEvents() {
        fileManager.writeEvents(new ArrayList<Event>(this.events.values()), "events.txt");
    }

    public void saveCustomers() {
        fileManager.writeCustomers(new ArrayList<Customer>(this.customers.values()), "customers.txt");
    }

    public void saveEventAdmins() {
        fileManager.writeEventAdmins(new ArrayList<EventAdmin>(this.eventAdmins.values()), "eventAdmins.txt");
    }

    public void saveInvoices() {
        fileManager.writeInvoices(new ArrayList<Invoice>(this.invoices.values()), "invoices.txt");
    }

    public void printAllEvents() {
        for (Event event : this.events.values()) {
            System.out.println(event);
        }
    }

    public void RemoveEvent(int eventId) {
        this.events.remove(eventId);
    }

    public boolean authenticateCustomer(String usernameIn, String passwordIn) {
        for (Customer customer : this.customers.values()) {
            if (customer.getUsername().equals(usernameIn) && customer.getPassword().equals(passwordIn)) {
                return true;
            }
        }
        
        return false;
    }
    public boolean authenticateEventAdmin(String usernameIn, String passwordIn) {
        for (EventAdmin admin : this.eventAdmins.values()) {
            if (admin.getUsername().equals(usernameIn) && admin.getPassword().equals(passwordIn)) {
                return true;
            }
        }
        
        return false;
    }

    public Invoice makePurchase(Customer customerIn , Event eventIn , int qty ) {
        Invoice newInvoice = new Invoice(customerIn, eventIn, qty);
        addNewInvoice(newInvoice);
        return newInvoice;

    }


}
