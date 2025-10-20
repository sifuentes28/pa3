
import java.util.Map;

public class SystemAdmin implements AdminOperations {

    private String firstName;
    private String lastName;

    // ===== CONSTRUCTOR =====
    public SystemAdmin(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // ===== VIEW ALL USERS =====
    public void viewAllUsers(TicketMiner tm) {
        System.out.println("===== ALL CUSTOMERS =====");
        if (tm.getCustomers().isEmpty()) {
            System.out.println("No customers found.");
        } else {
            for (Customer c : tm.getCustomers().values()) {
                System.out.printf("ID: %d | Name: %s %s | Username: %s | Balance: $%.2f | Tickets: %d | Membership: %s%n",
                        c.getId(), c.getFirstName(), c.getLastName(), c.getUsername(),
                        c.getMoneyAvailable(), c.getConcertsPurchased(),
                        (c.getHasMembership() ? "Yes" : "No"));
            }
        }

        System.out.println("\n===== ALL EVENT ADMINS =====");
        if (tm.getAdmins().isEmpty()) {
            System.out.println("No event admins found.");
        } else {
            for (EventAdmin admin : tm.getAdmins().values()) {
                System.out.printf("ID: %d | Name: %s %s | Username: %s | Events Managed: %d%n",
                        admin.getId(), admin.getFirstName(), admin.getLastName(),
                        admin.getUsername(), admin.getMyEvents().size());
            }
        }
    }

    // ===== VIEW ALL EVENTS =====
    @Override
    public void viewAllEvents(TicketMiner tm) {
        System.out.println("===== ALL EVENTS =====");
        Map<Integer, Event> events = tm.getEvents();

        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }

        for (Event e : events.values()) {
            System.out.printf("""
                    Event ID: %d
                    %s
                    %s
                    %s, Event Type: %s
                    Venue: %s (%s)
                    Capacity: %d | Cost: $%.2f
                    VIP: $%.2f | Gold: $%.2f | Silver: $%.2f | Bronze: $%.2f | General Admission: $%.2f
                    =====================
                    """,
                    e.getEventId(), e.getName(), e.getDate(), e.getTime(), e.getEventType(),
                    e.getVenue().getName(), e.getVenue().getVenueType(),
                    e.getVenue().getCapacity(), e.getCost(),
                    e.getVipPrice(), e.getGoldPrice(), e.getSilverPrice(),
                    e.getBronzePrice(), e.getGeneralAdmissionPrice());
        }
    }

    // ===== ENQUIRE ABOUT SPECIFIC EVENT =====
    @Override
    public void enquireEvent(TicketMiner tm, String query) {
        try {
            Event e = null;

            // ===== Find event by ID or name =====
            if (query.matches("\\d+")) {
                e = tm.getEvents().get(Integer.parseInt(query));
            } else {
                for (Event ev : tm.getEvents().values()) {
                    if (ev.getName().equalsIgnoreCase(query)) {
                        e = ev;
                        break;
                    }
                }
            }

            if (e == null) {
                System.out.println("Event not found. Please verify ID or name.");
                return;
            }

            // ===== Gather sales info =====
            int vipSold = 0, goldSold = 0, silverSold = 0, bronzeSold = 0, generalSold = 0;
            double vipRev = 0, goldRev = 0, silverRev = 0, bronzeRev = 0, generalRev = 0;

            for (Invoice inv : tm.getInvoices()) {
                if (inv.getEvent().getEventId() == e.getEventId()) {
                    String type = inv.getTicketType().trim().toLowerCase();
                    switch (type) {
                        case "vip" -> {
                            vipSold += inv.getQuantity();
                            vipRev += inv.getSubtotal();
                        }
                        case "gold" -> {
                            goldSold += inv.getQuantity();
                            goldRev += inv.getSubtotal();
                        }
                        case "silver" -> {
                            silverSold += inv.getQuantity();
                            silverRev += inv.getSubtotal();
                        }
                        case "bronze" -> {
                            bronzeSold += inv.getQuantity();
                            bronzeRev += inv.getSubtotal();
                        }
                        case "general admission" -> {
                            generalSold += inv.getQuantity();
                            generalRev += inv.getSubtotal();
                        }
                    }
                }
            }

            int totalSold = vipSold + goldSold + silverSold + bronzeSold + generalSold;
            double totalRevenue = vipRev + goldRev + silverRev + bronzeRev + generalRev;

            // ===== Compute expected seat totals =====
            int capacity = e.getVenue().getCapacity();
            int totalVipSeats = (int) (capacity * (e.getVipPct() / 100.0));
            int totalGoldSeats = (int) (capacity * (e.getGoldPct() / 100.0));
            int totalSilverSeats = (int) (capacity * (e.getSilverPct() / 100.0));
            int totalBronzeSeats = (int) (capacity * (e.getBronzePct() / 100.0));
            int totalGeneralSeats = (int) (capacity * (e.getGeneralPct() / 100.0));

            // ===== Remaining seats =====
            int vipRemaining = totalVipSeats - vipSold;
            int goldRemaining = totalGoldSeats - goldSold;
            int silverRemaining = totalSilverSeats - silverSold;
            int bronzeRemaining = totalBronzeSeats - bronzeSold;
            int generalRemaining = totalGeneralSeats - generalSold;
            int totalRemaining = vipRemaining + goldRemaining + silverRemaining + bronzeRemaining + generalRemaining;

            // ===== Expected and actual profits =====
            double expectedRevenue
                    = (e.getVipPrice() * totalVipSeats)
                    + (e.getGoldPrice() * totalGoldSeats)
                    + (e.getSilverPrice() * totalSilverSeats)
                    + (e.getBronzePrice() * totalBronzeSeats)
                    + (e.getGeneralAdmissionPrice() * totalGeneralSeats);

            double expectedProfit = expectedRevenue - e.getCost();
            double actualProfit = totalRevenue - e.getCost();

            // ===== Display event details =====
            System.out.println("Event ID: " + e.getEventId());
            System.out.println(e.getName());
            System.out.println(e.getDate());
            System.out.println(e.getTime() + ", Event Type: " + e.getEventType());
            System.out.println("Event Capacity: " + capacity);
            System.out.println("Total Seats sold: " + totalSold);
            System.out.println("Total VIP Seats Sold: " + vipSold);
            System.out.println("Total Gold Seats Sold: " + goldSold);
            System.out.println("Total Silver Seats Sold: " + silverSold);
            System.out.println("Total Bronze Seats Sold: " + bronzeSold);
            System.out.println("Total General Adm Seats Sold: " + generalSold);
            System.out.println();
            System.out.println("Remaining VIP Seats: " + vipRemaining);
            System.out.println("Remaining Gold Seats: " + goldRemaining);
            System.out.println("Remaining Silver Seats: " + silverRemaining);
            System.out.println("Remaining Bronze Seats: " + bronzeRemaining);
            System.out.println("Remaining General Adm Seats: " + generalRemaining);
            System.out.println("Total Remaining Seats (Excluding Reserved): " + totalRemaining);
            System.out.println();
            System.out.printf("Total revenue for VIP tickets: $%.2f%n", vipRev);
            System.out.printf("Total revenue for Gold tickets: $%.2f%n", goldRev);
            System.out.printf("Total revenue for Silver tickets: $%.2f%n", silverRev);
            System.out.printf("Total revenue for Bronze tickets: $%.2f%n", bronzeRev);
            System.out.printf("Total revenue for General Admission tickets: $%.2f%n", generalRev);
            System.out.printf("Total revenue for all tickets: $%.2f%n", totalRevenue);
            System.out.printf("Expected profit (Sell Out): $%.2f%n", expectedProfit);
            System.out.printf("Actual profit: $%.2f%n", actualProfit);
            System.out.println("=====================");

        } catch (NumberFormatException ex) {
            System.out.println("Invalid event ID format. Please enter a number or event name.");
        } catch (NullPointerException ex) {
            System.out.println("Error: Event data is incomplete or corrupted.");
        } catch (Exception ex) {
            System.out.println("Unexpected error while retrieving event details: " + ex.getMessage());
        }
    }

}
