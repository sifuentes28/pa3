
import java.io.*;
import java.util.*;

public class FileManager {

    private final String customerFile = "CustomerListPA2(Sheet1).csv";
    private final String eventFile = "EventListPA2(Sheet1).csv";
    private final String adminFile = "EventAdmin.csv";
    private final String invoiceFile = "invoices.csv";

    // ===== CUSTOMERS =====
    public List<Customer> readCustomers() {
        List<Customer> customers = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(customerFile))) {
            reader.readLine(); // skip header
            String line;
            int row = 1;
            while ((line = reader.readLine()) != null) {
                row++;
                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(",");
                    int id = Integer.parseInt(parts[0].trim());
                    String firstName = parts[1].trim();
                    String lastName = parts[2].trim();
                    double balance = Double.parseDouble(parts[3].trim());
                    int tickets = Integer.parseInt(parts[4].trim());
                    boolean membership = parts[5].trim().equalsIgnoreCase("yes");
                    String username = parts[6].trim();
                    String password = parts[7].trim();

                    //  Create customer through factory
                    Customer c = (Customer) UserFactory.createUser(
                            "customer", firstName, lastName, username, password, id,
                            balance, tickets, membership);

                    customers.add(c);

                } catch (InvalidUserTypeException ex) {
                    System.out.println("Skipping invalid customer role at row " + row + ": " + ex.getMessage());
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
        String outputFile = "CustomerListPA2_Output.csv";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            // Write CSV header
            writer.write(String.join(",",
                    "Customer ID",
                    "First Name",
                    "Last Name",
                    "Username",
                    "Password",
                    "Balance",
                    "Membership",
                    "Tickets Purchased",
                    "Total Transactions"));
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
            reader.readLine(); // skip header
            String line;
            int row = 1;
            while ((line = reader.readLine()) != null) {
                row++;
                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(",");

                    int eventId = Integer.parseInt(parts[0].trim());
                    String type = parts[1].trim();
                    String name = parts[2].trim();
                    String date = parts[3].trim();
                    String time = parts[4].trim();

                    double vip = Double.parseDouble(parts[5].trim());
                    double gold = Double.parseDouble(parts[6].trim());
                    double silver = Double.parseDouble(parts[7].trim());
                    double bronze = Double.parseDouble(parts[8].trim());
                    double ga = Double.parseDouble(parts[9].trim());

                    String venueName = parts[10].trim();
                    int unavailablePct = Integer.parseInt(parts[11].trim());
                    String venueType = parts[12].trim();
                    int capacity = Integer.parseInt(parts[13].trim());
                    double cost = Double.parseDouble(parts[14].trim());

                    int vipPct = Integer.parseInt(parts[15].trim());
                    int goldPct = Integer.parseInt(parts[16].trim());
                    int silverPct = Integer.parseInt(parts[17].trim());
                    int bronzePct = Integer.parseInt(parts[18].trim());
                    int gaPct = Integer.parseInt(parts[19].trim());
                    int reservedPct = Integer.parseInt(parts[20].trim());

                    // Fireworks (optional)
                    boolean fireworksPlanned = false;
                    double fireworksCost = 0.0;
                    if (parts.length > 21) {
                        fireworksPlanned = parts[21].trim().equalsIgnoreCase("yes");
                    }
                    if (fireworksPlanned && parts.length > 22 && !parts[22].trim().isEmpty()) {
                        fireworksCost = Double.parseDouble(parts[22].trim());
                    }

                    // Build venue
                    Venue venue;
                    try {
                        venue = VenueFactory.createVenue(venueName, unavailablePct, venueType, capacity, cost);
                    } catch (InvalidVenueTypeException vex) {
                        System.out.println("Skipping invalid venue type row " + row + ": " + vex.getMessage());
                        continue; // Skip this row entirely since venue is invalid
                    }

                    // Build event
                    try {
                        Event e = EventFactory.createEvent(eventId, type, name, date, time,
                                vip, gold, silver, bronze, ga, cost,
                                vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                                venue, fireworksPlanned, fireworksCost);
                        events.add(e);
                    } catch (InvalidEventTypeException ex) {
                        System.out.println("Skipping invalid event type row " + row + ": " + ex.getMessage());
                    }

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
            reader.readLine(); // skip header
            String line;
            int row = 1;
            while ((line = reader.readLine()) != null) {
                row++;
                if (line.isBlank()) {
                    continue;
                }

                try {
                    String[] parts = line.split(",");
                    int id = Integer.parseInt(parts[0].trim());
                    String first = parts[1].trim();
                    String last = parts[2].trim();
                    String username = parts[4].trim();
                    String password = parts[5].trim();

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
