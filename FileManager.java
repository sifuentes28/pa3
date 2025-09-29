
import java.io.*;
import java.util.*;

public class FileManager {

    private final String customerFile = "CustomerListPA1(Sheet1).csv";
    private final String eventFile = "EventListPA1(Sheet1).csv";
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

                    customers.add(new Customer(firstName, lastName, username, password,
                            id, balance, tickets, membership));
                } catch (Exception ex) {
                    System.out.println("Skipping malformed customer row " + row + ": " + ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading customers: " + e.getMessage());
        }
        return customers;
    }

    public void writeCustomers(List<Customer> customers) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(customerFile))) {
            writer.write("ID,First Name,Last Name,Balance,Tickets Purchased,Membership,Username,Password\n");
            for (Customer c : customers) {
                writer.write(c.getId() + ","
                        + c.getFirstName() + ","
                        + c.getLastName() + ","
                        + c.getMoneyAvailable() + ","
                        + c.getConcertsPurchased() + ","
                        + (c.getHasMembership() ? "Yes" : "No") + ","
                        + c.getUsername() + ","
                        + c.getPassword() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing customers: " + e.getMessage());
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
                    switch (venueType.toLowerCase()) {
                        case "arena":
                            venue = new Arena(venueName, unavailablePct, venueType, capacity, cost);
                            break;
                        case "stadium":
                            venue = new Stadium(venueName, unavailablePct, venueType, capacity, cost);
                            break;
                        case "auditorium":
                            venue = new Auditorium(venueName, unavailablePct, venueType, capacity, cost);
                            break;
                        default:
                            venue = new OpenAir(venueName, unavailablePct, venueType, capacity, cost);
                            break;
                    }

                    // Build event
                    Event e = null;
                    switch (type.toLowerCase()) {
                        case "concert":
                            e = new Concert(eventId, type, name, date, time, vip, gold, silver, bronze, ga, cost,
                                    vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                                    venue, fireworksPlanned, fireworksCost);
                            break;
                        case "festival":
                            e = new Festival(eventId, type, name, date, time, vip, gold, silver, bronze, ga, cost,
                                    vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                                    venue, fireworksPlanned, fireworksCost);
                            break;
                        case "sport":
                            e = new Sport(eventId, type, name, date, time, vip, gold, silver, bronze, ga, cost,
                                    vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                                    venue, fireworksPlanned, fireworksCost);
                            break;
                        default:
                            System.out.println("Skipping invalid event type row " + row);
                            continue;
                    }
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

    public void writeEvents(List<Event> events) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(eventFile))) {
            writer.write("Event ID,Event Type,Name,Date,Time,VIP Price,Gold Price,Silver Price,Bronze Price,General Admission Price,Venue Name,Pct Seats Unavailable,Venue Type,Capacity,Cost,VIP Pct,Gold Pct,Silver Pct,Bronze Pct,General Admission Pct,Reserved Extra Pct,Fireworks Planned,Fireworks Cost\n");
            for (Event e : events) {
                writer.write(e.getEventId() + ","
                        + e.getEventType() + ","
                        + e.getName() + ","
                        + e.getDate() + ","
                        + e.getTime() + ","
                        + e.getVipPrice() + ","
                        + e.getGoldPrice() + ","
                        + e.getSilverPrice() + ","
                        + e.getBronzePrice() + ","
                        + e.getGeneralAdmissionPrice() + ","
                        + e.getVenue().getName() + ","
                        + e.getVenue().getPctSeatsUnavailable() + ","
                        + e.getVenue().getVenueType() + ","
                        + e.getVenue().getCapacity() + ","
                        + e.getCost() + ","
                        + e.getVipPct() + ","
                        + e.getGoldPct() + ","
                        + e.getSilverPct() + ","
                        + e.getBronzePct() + ","
                        + e.getGeneralPct() + ","
                        + e.getReservedExtraPct() + ","
                        + (e.getFireworksPlanned() ? "Yes" : "No") + ","
                        + (e.getFireworksPlanned() ? e.getFireworksCost() : "") + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing events: " + e.getMessage());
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

                    admins.add(new EventAdmin(first, last, username, password, id));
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
