
import java.io.*;
import java.util.*;

public class FileManager {

    private final String customerFile = "CustomerListPA3(Sheet1).csv";
    private final String eventFile = "EventListPA3(Sheet1).csv";
    private final String adminFile = "EventAdmin.csv";
    private final String invoiceFile = "invoices.csv";
    private List<String> customerHeaderOrder = new ArrayList<>();
    private List<String> adminHeaderOrder = new ArrayList<>();
    private List<String> eventHeaderOrder = new ArrayList<>();

    // ===== CUSTOMERS =====
    public List<Customer> readCustomers() {
        List<Customer> customers = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(customerFile))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                return customers;
            }

            // Build header map
            List<String> customerHeaderOrder = new ArrayList<>(Arrays.asList(headerLine.split(",")));
            Map<String, Integer> headerMap = new HashMap<>();
            for (int i = 0; i < customerHeaderOrder.size(); i++) {
                headerMap.put(customerHeaderOrder.get(i).trim(), i);
            }

            String line;
            int row = 1;
            while ((line = reader.readLine()) != null) {
                row++;
                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(",");

                    int id = Integer.parseInt(parts[headerMap.get("ID")].trim());
                    String firstName = parts[headerMap.get("First Name")].trim();
                    String lastName = parts[headerMap.get("Last Name")].trim();
                    double balance = Double.parseDouble(parts[headerMap.get("Money Available")].trim());
                    int tickets = Integer.parseInt(parts[headerMap.get("Concerts Purchased")].trim());
                    boolean membership = parts[headerMap.get("TicketMiner Membership")].trim().equalsIgnoreCase("true");
                    String username = parts[headerMap.get("Username")].trim();
                    String password = parts[headerMap.get("Password")].trim();

                    // Create customer through factory
                    Customer c = (Customer) UserFactory.createUser(
                            "customer", firstName, lastName, username, password, id,
                            balance, tickets, membership);

                    customers.add(c);

                } catch (Exception ex) {
                    System.out.println("Skipping malformed customer row " + row + ": " + ex.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading customers: " + e.getMessage());
        }

        return customers;
    }

    public void writeCustomers(Map<String, Customer> customers) {
        String outputFile = "CustomerListPA3_Output.csv";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            // Write CSV header
            if (!this.customerHeaderOrder.isEmpty()) {
                writer.write(String.join(",", adminHeaderOrder));
                writer.newLine();
            } else {
                ArrayList<String> defaultHeader = new ArrayList<>(Arrays.asList(
                        "ID", "First Name", "Last Name", "Username", "Password",
                        "Money Available", "TicketMiner Membership", "Concerts Purchased"
                ));

                writer.write(" ID,First Name,Last Name,Username,Password,Money Available,TicketMiner Membership,Concerts Purchased");
                for (Customer customer : customers.values()) {
                    StringBuilder row = new StringBuilder();
                    row.append(customer.getId()).append(",")
                            .append(customer.getFirstName()).append(",")
                            .append(customer.getLastName()).append(",")
                            .append(customer.getUsername()).append(",")
                            .append(customer.getPassword()).append(",")
                            .append(String.format("%.2f", customer.getMoneyAvailable())).append(",")
                            .append(customer.getHasMembership() ? "Yes" : "No").append(",")
                            .append(customer.getConcertsPurchased());

                    writer.write(row.toString());
                    writer.newLine();

                }
                writer.newLine();
            }
            writer.newLine();

            // Loop through all customers in memory
            for (Customer customer : customers.values()) {

                // Calculate transaction count (based on invoices)
                int totalTransactions = customer.getInvoices() != null
                        ? customer.getInvoices().size()
                        : 0;

                // Write customer data
                StringBuilder row = new StringBuilder();
                row.append(customer.getId()).append(",")
                        .append(customer.getFirstName()).append(",")
                        .append(customer.getLastName()).append(",")
                        .append(customer.getUsername()).append(",")
                        .append(customer.getPassword()).append(",")
                        .append(String.format("%.2f", customer.getMoneyAvailable())).append(",")
                        .append(customer.getHasMembership() ? "Yes" : "No").append(",")
                        .append(customer.getConcertsPurchased()).append(",")
                        .append(totalTransactions);

                writer.write(row.toString());
                writer.newLine();
            }

            System.out.println(" Customer list successfully written to " + outputFile);

        } catch (IOException exception) {
            System.out.println(" Error writing customer list: " + exception.getMessage());
        }
    }

    // ===== EVENTS =====
    public List<Event> readEvents() {
        List<Event> events = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(eventFile))) {
            String headerLine = reader.readLine(); // read header first
            if (headerLine == null) {
                System.out.println("Empty event file.");
                return events;
            }

            // Split headers and build map of header name → index
            String[] headers = headerLine.split(",");
            Map<String, Integer> headerMap = new HashMap<>();
            for (int i = 0; i < headers.length; i++) {
                headerMap.put(headers[i].trim(), i);
            }

            String line;
            int row = 1;
            while ((line = reader.readLine()) != null) {
                row++;
                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(",");

                    // Safely access values by header name
                    int eventId = Integer.parseInt(parts[headerMap.get("Event ID")].trim());
                    String type = parts[headerMap.get("Event Type")].trim();
                    String name = parts[headerMap.get("Name")].trim();
                    String date = parts[headerMap.get("Date")].trim();
                    String time = parts[headerMap.get("Time")].trim();

                    double vip = Double.parseDouble(parts[headerMap.get("VIP Price")].trim());
                    double gold = Double.parseDouble(parts[headerMap.get("Gold Price")].trim());
                    double silver = Double.parseDouble(parts[headerMap.get("Silver Price")].trim());
                    double bronze = Double.parseDouble(parts[headerMap.get("Bronze Price")].trim());
                    double ga = Double.parseDouble(parts[headerMap.get("General Admission Price")].trim());

                    String venueName = parts[headerMap.get("Venue Name")].trim();
                    int unavailablePct = Integer.parseInt(parts[headerMap.get("Pct Seats Unavailable")].trim());
                    String venueType = parts[headerMap.get("Venue Type")].trim();
                    int capacity = Integer.parseInt(parts[headerMap.get("Capacity")].trim());
                    double cost = Double.parseDouble(parts[headerMap.get("Cost")].trim());

                    int vipPct = Integer.parseInt(parts[headerMap.get("VIP Pct")].trim());
                    int goldPct = Integer.parseInt(parts[headerMap.get("Gold Pct")].trim());
                    int silverPct = Integer.parseInt(parts[headerMap.get("Silver Pct")].trim());
                    int bronzePct = Integer.parseInt(parts[headerMap.get("Bronze Pct")].trim());
                    int gaPct = Integer.parseInt(parts[headerMap.get("General Admission Pct")].trim());
                    int reservedPct = Integer.parseInt(parts[headerMap.get("Reserved Extra Pct")].trim());

                    boolean fireworksPlanned = false;
                    double fireworksCost = 0.0;
                    if (headerMap.containsKey("Fireworks Planned")) {
                        fireworksPlanned = parts[headerMap.get("Fireworks Planned")].trim().equalsIgnoreCase("yes");
                    }
                    if (fireworksPlanned && headerMap.containsKey("Fireworks Cost")) {
                        String val = parts[headerMap.get("Fireworks Cost")].trim();
                        if (!val.isEmpty()) {
                            fireworksCost = Double.parseDouble(val);
                        }
                    }

                    // Build venue and event
                    Venue venue = VenueFactory.createVenue(venueName, unavailablePct, venueType, capacity, cost);
                    Event e = EventFactory.createEvent(eventId, type, name, date, time,
                            vip, gold, silver, bronze, ga, cost,
                            vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                            venue, fireworksPlanned, fireworksCost);

                    events.add(e);

                } catch (Exception ex) {
                    System.out.println("Skipping malformed event row " + row + ": " + ex.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading events: " + e.getMessage());
        }

        return events;
    }

    public void writeEvents(Map<Integer, Event> events, List<Invoice> invoices) {
        String outputFile = "EventListPA2_Output.csv";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            // Write header row 
            writer.write(String.join(",",
                    "Event ID",
                    "Event Type",
                    "Name",
                    "Date",
                    "Time",
                    "Venue Name",
                    "Pct Seats Unavailable",
                    "Venue Type",
                    "Capacity",
                    "Cost",
                    "VIP Price",
                    "Gold Price",
                    "Silver Price",
                    "Bronze Price",
                    "General Admission Price",
                    "VIP Pct",
                    "Gold Pct",
                    "Silver Pct",
                    "Bronze Pct",
                    "General Admission Pct",
                    "Reserved Extra Pct",
                    "Fireworks Planned",
                    "Fireworks Cost",
                    "VIP Seats Sold",
                    "Gold Seats Sold",
                    "Silver Seats Sold",
                    "Bronze Seats Sold",
                    "General Admission Seats Sold",
                    "Total VIP Revenue",
                    "Total Gold Revenue",
                    "Total Silver Revenue",
                    "Total Bronze Revenue",
                    "Total General Admission Revenue"
            ));
            writer.newLine();

            // Write event data with computed totals
            for (Event event : events.values()) {
                // Initialized counters for seat sales and revenues
                int vipSeatsSold = 0;
                int goldSeatsSold = 0;
                int silverSeatsSold = 0;
                int bronzeSeatsSold = 0;
                int generalSeatsSold = 0;

                double vipRevenue = 0.0;
                double goldRevenue = 0.0;
                double silverRevenue = 0.0;
                double bronzeRevenue = 0.0;
                double generalRevenue = 0.0;

                // Loop through invoices to gather sales for this event
                for (Invoice invoice : invoices) {
                    if (invoice.getEvent().getEventId() == event.getEventId()) {
                        String ticketType = invoice.getTicketType().trim().toLowerCase();

                        switch (ticketType) {
                            case "vip" -> {
                                vipSeatsSold += invoice.getQuantity();
                                vipRevenue += invoice.getSubtotal();
                            }
                            case "gold" -> {
                                goldSeatsSold += invoice.getQuantity();
                                goldRevenue += invoice.getSubtotal();
                            }
                            case "silver" -> {
                                silverSeatsSold += invoice.getQuantity();
                                silverRevenue += invoice.getSubtotal();
                            }
                            case "bronze" -> {
                                bronzeSeatsSold += invoice.getQuantity();
                                bronzeRevenue += invoice.getSubtotal();
                            }
                            case "general admission" -> {
                                generalSeatsSold += invoice.getQuantity();
                                generalRevenue += invoice.getSubtotal();
                            }
                        }
                    }
                }

                // Build CSV line for this event
                StringBuilder row = new StringBuilder();
                row.append(event.getEventId()).append(",")
                        .append(event.getEventType()).append(",")
                        .append(event.getName()).append(",")
                        .append(event.getDate()).append(",")
                        .append(event.getTime()).append(",")
                        .append(event.getVenue().getName()).append(",")
                        .append(event.getVenue().getPctSeatsUnavailable()).append(",")
                        .append(event.getVenue().getVenueType()).append(",")
                        .append(event.getVenue().getCapacity()).append(",")
                        .append(event.getCost()).append(",")
                        .append(event.getVipPrice()).append(",")
                        .append(event.getGoldPrice()).append(",")
                        .append(event.getSilverPrice()).append(",")
                        .append(event.getBronzePrice()).append(",")
                        .append(event.getGeneralAdmissionPrice()).append(",")
                        .append(event.getVipPct()).append(",")
                        .append(event.getGoldPct()).append(",")
                        .append(event.getSilverPct()).append(",")
                        .append(event.getBronzePct()).append(",")
                        .append(event.getGeneralPct()).append(",")
                        .append(event.getReservedExtraPct()).append(",")
                        .append(event.getFireworksPlanned() ? "Yes" : "No").append(",")
                        .append(event.getFireworksPlanned() ? event.getFireworksCost() : "").append(",")
                        .append(vipSeatsSold).append(",")
                        .append(goldSeatsSold).append(",")
                        .append(silverSeatsSold).append(",")
                        .append(bronzeSeatsSold).append(",")
                        .append(generalSeatsSold).append(",")
                        .append(String.format("%.2f", vipRevenue)).append(",")
                        .append(String.format("%.2f", goldRevenue)).append(",")
                        .append(String.format("%.2f", silverRevenue)).append(",")
                        .append(String.format("%.2f", bronzeRevenue)).append(",")
                        .append(String.format("%.2f", generalRevenue));

                writer.write(row.toString());
                writer.newLine();
            }

            System.out.println(" New event list written successfully to " + outputFile);

        } catch (IOException exception) {
            System.out.println(" Error writing event list: " + exception.getMessage());
        }
    }

    // ===== ADMINS =====
    public List<EventAdmin> readAdmins() {
        List<EventAdmin> admins = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(adminFile))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                return admins;
            }

            // Build header map dynamically
            String[] headers = headerLine.split(",");
            Map<String, Integer> headerMap = new HashMap<>();
            for (int i = 0; i < headers.length; i++) {
                headerMap.put(headers[i].trim(), i);
            }

            String line;
            int row = 1;
            while ((line = reader.readLine()) != null) {
                row++;
                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(",");

                    // Access columns by header name (safe against reordering)
                    int id = Integer.parseInt(parts[headerMap.get("ID")].trim());
                    String first = parts[headerMap.get("First Name")].trim();
                    String last = parts[headerMap.get("Last Name")].trim();
                    String username = parts[headerMap.get("Username")].trim();
                    String password = parts[headerMap.get("Password")].trim();

                    // Create admin through factory
                    EventAdmin admin = (EventAdmin) UserFactory.createUser(
                            "admin", first, last, username, password, id, null, null, null);

                    admins.add(admin);

                } catch (InvalidUserTypeException ex) {
                    System.out.println("Skipping invalid admin role at row " + row + ": " + ex.getMessage());
                } catch (Exception ex) {
                    System.out.println("Skipping malformed admin row " + row + ": " + ex.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading admins: " + e.getMessage());
        }

        return admins;
    }

    public void writeAdmins(List<EventAdmin> admins) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(adminFile))) {
            writer.write("ID,First Name,Last Name,Event Qty,Username,Password\n");
            for (EventAdmin a : admins) {
                writer.write(a.getId() + ","
                        + a.getFirstName() + ","
                        + a.getLastName() + ","
                        + a.getMyEvents().size() + ","
                        + a.getUsername() + ","
                        + a.getPassword() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing admins: " + e.getMessage());
        }
    }

    // ===== INVOICES =====
    public void writeInvoices(List<Invoice> invoices) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(invoiceFile))) {
            writer.write("Invoice ID,Customer ID,Event ID,Ticket Type,Quantity,Subtotal,Fees,Total\n");
            for (Invoice inv : invoices) {
                writer.write(inv.getInvoiceId() + ","
                        + inv.getCustomer().getId() + ","
                        + inv.getEvent().getEventId() + ","
                        + inv.getTicketType() + ","
                        + inv.getQuantity() + ","
                        + inv.getSubtotal() + ","
                        + inv.getFees() + ","
                        + inv.getTotal() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing invoices: " + e.getMessage());
        }
    }
}
