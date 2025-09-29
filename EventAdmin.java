
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class EventAdmin extends User {

    private Map<Integer, Event> myEvents = new LinkedHashMap<>();

    // ===== CONSTRUCTOR =====
    public EventAdmin(String firstName, String lastName, String username, String password, int id) {
        super(firstName, lastName, username, password, id);
    }

    public Map<Integer, Event> getMyEvents() {
        return myEvents;
    }

    // ===== LOGIN =====
    @Override
    public boolean login(String username, String password) throws AuthenticationException {
        if (!this.getUsername().equals(username) || !this.getPassword().equals(password)) {
            throw new AuthenticationException("Invalid username or password.");
        }
        return true;
    }

    // ===== VIEW ALL EVENTS =====
    public void viewEvents(Map<Integer, Event> events) {
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        System.out.println("===== ALL EVENTS =====");
        for (Event e : events.values()) {
            System.out.println(e);
        }
        System.out.println("======================");
    }

    // ===== VIEW MY EVENTS =====
    public void viewMyEvents() {
        if (myEvents.isEmpty()) {
            System.out.println("You have no events assigned.");
            return;
        }

        System.out.println("===== YOUR EVENTS =====");
        for (Event e : myEvents.values()) {
            System.out.println(e);
        }
        System.out.println("=======================");
    }

    // ===== EDIT MY EVENT =====
    public void editMyEvent(int eventId) throws InvalidEventIDException {
        Scanner scnr = new Scanner(System.in);

        Event event = myEvents.get(eventId);
        if (event == null) {
            throw new InvalidEventIDException("Event ID " + eventId + " not found or not assigned to you.");
        }

        System.out.println("Editing Event: " + event.getName());
        boolean editing = true;

        while (editing) {
            System.out.println("What would you like to edit?");
            System.out.println("1. Name");
            System.out.println("2. Date (MM-DD-YYYY)");
            System.out.println("3. Time (HH:MM AM/PM)");
            System.out.println("4. VIP Price");
            System.out.println("5. Gold Price");
            System.out.println("6. Silver Price");
            System.out.println("7. Bronze Price");
            System.out.println("8. General Admission Price");
            System.out.println("9. Quit Editing");

            int choice = scnr.nextInt();
            scnr.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter new name: ");
                        event.setName(scnr.nextLine().trim());
                        break;
                    case 2:
                        System.out.print("Enter new date (MM-DD-YYYY): ");
                        String dateInput = scnr.nextLine().trim();
                        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
                        try {
                            LocalDate parsedDate = LocalDate.parse(dateInput, dateFormatter);
                            event.setDate(parsedDate.format(dateFormatter));
                        } catch (DateTimeParseException e) {
                            System.out.println("Invalid date. Please use MM-DD-YYYY and ensure it’s a real calendar date.");
                            continue;
                        }
                        break;
                    case 3:
                        System.out.print("Enter new time (HH:MM AM/PM): ");
                        String timeInput = scnr.nextLine().trim();
                        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
                        try {
                            LocalTime parsedTime = LocalTime.parse(timeInput, timeFormatter);
                            event.setTime(parsedTime.format(timeFormatter));
                        } catch (DateTimeParseException e) {
                            System.out.println("Invalid time. Please use HH:MM AM/PM and ensure it’s valid.");
                            continue;
                        }
                        break;
                    case 4:
                        System.out.print("Enter new VIP price: ");
                        event.setVipPrice(Double.parseDouble(scnr.nextLine().trim()));
                        break;
                    case 5:
                        System.out.print("Enter new Gold price: ");
                        event.setGoldPrice(Double.parseDouble(scnr.nextLine().trim()));
                        break;
                    case 6:
                        System.out.print("Enter new Silver price: ");
                        event.setSilverPrice(Double.parseDouble(scnr.nextLine().trim()));
                        break;
                    case 7:
                        System.out.print("Enter new Bronze price: ");
                        event.setBronzePrice(Double.parseDouble(scnr.nextLine().trim()));
                        break;
                    case 8:
                        System.out.print("Enter new General Admission price: ");
                        event.setGeneralAdmissionPrice(Double.parseDouble(scnr.nextLine().trim()));
                        break;
                    case 9:
                        editing = false;
                        System.out.println("Exiting edit menu.");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }

                if (choice >= 1 && choice <= 8) {
                    System.out.println("Edit successful.");
                    Logger.getInstance().log(this.getUsername(),
                            "Edited event: " + event.getName() + " (ID " + event.getEventId() + ")");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid numeric input. Please try again.");
            }
        }
    }

    // ===== DELETEs MY EVENT =====
    public void deleteMyEvent(int eventId, Map<Integer, Event> globalEvents) throws InvalidEventIDException {
        Event event = myEvents.remove(eventId);
        if (event == null) {
            throw new InvalidEventIDException("Event ID " + eventId + " not found or not assigned to you.");
        }
        globalEvents.remove(eventId);
        System.out.println("Event deleted successfully.");
        Logger.getInstance().log(this.getUsername(),
                "Deleted event: " + event.getName() + " (ID " + eventId + ")");
    }

    // ===== ADDs EVENT =====
    public void addEvent(Map<Integer, Event> globalEvents)
            throws InvalidEventTypeException, InvalidEventIDException {

        Scanner scnr = new Scanner(System.in);

        try {
            System.out.println("Add Event selected.");

            // Always keep HashMap key and Event.getEventId() the same
            int eventId = globalEvents.size() + 1;
            System.out.println("Assigned Event ID: " + eventId);

            // Event type validation
            System.out.print("Enter Event Type (concert / festival / sport): ");
            String type = scnr.nextLine().trim().toLowerCase();
            if (!(type.equals("concert") || type.equals("festival") || type.equals("sport"))) {
                throw new InvalidEventTypeException("Invalid event type: " + type);
            }

            System.out.print("Enter Event Name: ");
            String name = scnr.nextLine().trim();

            // ===== DATE VALIDATION =====
            System.out.print("Enter Event Date (MM-DD-YYYY): ");
            String dateInput = scnr.nextLine().trim();
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
            LocalDate parsedDate;
            try {
                parsedDate = LocalDate.parse(dateInput, dateFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date. Please use MM-DD-YYYY and ensure it’s a real calendar date.");
            }
            String date = parsedDate.format(dateFormatter);

            // ===== TIME VALIDATION =====
            System.out.print("Enter Event Time (HH:MM AM/PM): ");
            String timeInput = scnr.nextLine().trim();
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("hh:mm a");
            LocalTime parsedTime;
            try {
                parsedTime = LocalTime.parse(timeInput, timeFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid time. Please use HH:MM AM/PM and ensure it’s valid.");
            }
            String time = parsedTime.format(timeFormatter);

            // Ticket prices
            System.out.print("Enter VIP Price: ");
            double vip = Double.parseDouble(scnr.nextLine().trim());

            System.out.print("Enter Gold Price: ");
            double gold = Double.parseDouble(scnr.nextLine().trim());

            System.out.print("Enter Silver Price: ");
            double silver = Double.parseDouble(scnr.nextLine().trim());

            System.out.print("Enter Bronze Price: ");
            double bronze = Double.parseDouble(scnr.nextLine().trim());

            System.out.print("Enter General Admission Price: ");
            double ga = Double.parseDouble(scnr.nextLine().trim());

            // Venue info
            System.out.print("Enter Venue Type (arena / stadium / auditorium / openair): ");
            String venueType = scnr.nextLine().trim().toLowerCase();
            if (!(venueType.equals("arena") || venueType.equals("stadium")
                    || venueType.equals("auditorium") || venueType.equals("openair"))) {
                throw new IllegalArgumentException("Invalid venue type: " + venueType);
            }

            System.out.print("Enter Venue Name: ");
            String venueName = scnr.nextLine().trim();

            System.out.print("Enter % Seats Unavailable: ");
            int unavailablePct = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Enter Venue Capacity: ");
            int capacity = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Enter Venue Cost: ");
            double cost = Double.parseDouble(scnr.nextLine().trim());

            System.out.print("Enter VIP %: ");
            int vipPct = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Enter Gold %: ");
            int goldPct = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Enter Silver %: ");
            int silverPct = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Enter Bronze %: ");
            int bronzePct = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Enter General Admission %: ");
            int gaPct = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Enter Reserved Extra %: ");
            int reservedPct = Integer.parseInt(scnr.nextLine().trim());

            System.out.print("Are fireworks planned? (yes / no): ");
            boolean fireworksPlanned = scnr.nextLine().trim().equalsIgnoreCase("yes");

            double fireworksCost = 0.0;
            if (fireworksPlanned) {
                System.out.print("Enter Fireworks Cost: ");
                fireworksCost = Double.parseDouble(scnr.nextLine().trim());
            }

            // Build Venue
            Venue venue;
            switch (venueType) {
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
            }

            // Build Event
            Event newEvent;
            switch (type) {
                case "concert":
                    newEvent = new Concert(eventId, type, name, date, time, vip, gold, silver, bronze, ga, cost,
                            vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                            venue, fireworksPlanned, fireworksCost);
                    break;
                case "festival":
                    newEvent = new Festival(eventId, type, name, date, time, vip, gold, silver, bronze, ga, cost,
                            vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                            venue, fireworksPlanned, fireworksCost);
                    break;
                case "sport":
                    newEvent = new Sport(eventId, type, name, date, time, vip, gold, silver, bronze, ga, cost,
                            vipPct, goldPct, silverPct, bronzePct, gaPct, reservedPct,
                            venue, fireworksPlanned, fireworksCost);
                    break;
                default:
                    throw new InvalidEventTypeException("Invalid event type: " + type);
            }

            // Save into maps (key = ID, object ID = same)
            globalEvents.put(eventId, newEvent);
            myEvents.put(eventId, newEvent);

            System.out.println("Event added successfully and assigned to you.");
            Logger.getInstance().log(this.getUsername(),
                    "Added event: " + newEvent.getName() + " (ID " + eventId + ")");

        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input. Please enter a valid number.");
            Logger.getInstance().log(this.getUsername(), "Failed to add event: invalid number format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            Logger.getInstance().log(this.getUsername(), "Failed to add event: " + e.getMessage());
        }
    }
}
