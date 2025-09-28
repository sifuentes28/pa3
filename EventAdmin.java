
import java.util.LinkedHashMap;
import java.util.Scanner;

public class EventAdmin extends User {

    private LinkedHashMap<Integer, Event> adminsEvents;

    public EventAdmin(String firstName, String lastName, String username, String password, int id) {
        super(firstName, lastName, username, password, id);

        this.adminsEvents = new LinkedHashMap<Integer, Event>();
    }

    public void addToAdminsEvents(Event eventIn) {
        this.adminsEvents.put(eventIn.getEventId(), eventIn);
    }

    public LinkedHashMap<Integer, Event> getAdminsEvents() {
        return this.adminsEvents;
    }

    public void editEventDetails(int eventID) {
        Event event = adminsEvents.get(eventID);
        if (event == null) {
            System.out.println("Event ID not found.");
            return;
        }

        Scanner scnr = new Scanner(System.in);
        boolean editing = true;

        while (editing) {
            // print editable options (1–23)
            System.out.println("\nWhat would you like to edit?");
            System.out.println("1. Event Type\n2. Name\n3. Date\n4. Time\n5. VIP Price\n"
                    + "6. Gold Price\n7. Silver Price\n8. Bronze Price\n9. General Admission Price\n"
                    + "10. Venue Name\n11. Pct Seats Unavailable\n12. Venue Type\n13. Capacity\n14. Cost\n"
                    + "15. VIP Pct\n16. Gold Pct\n17. Silver Pct\n18. Bronze Pct\n19. General Admission Pct\n"
                    + "20. Reserved Extra Pct\n21. Fireworks Planned\n22. Fireworks Cost\n23. Quit Editing");

            int choice = scnr.nextInt();
            scnr.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("New Event Type: ");
                    event.setEventType(scnr.nextLine());
                    break;
                case 2:
                    System.out.print("New Name: ");
                    event.setName(scnr.nextLine());
                    break;
                case 3:
                    System.out.print("New Date: ");
                    event.setDate(scnr.nextLine());
                    break;
                case 4:
                    System.out.print("New Time: ");
                    event.setTime(scnr.nextLine());
                    break;
                case 5:
                    System.out.print("New VIP Price: ");
                    event.setVipPrice(scnr.nextDouble());
                    scnr.nextLine();
                    break;
                case 6:
                    System.out.print("New Gold Price: ");
                    event.setGoldPrice(scnr.nextDouble());
                    scnr.nextLine();
                    break;
                case 7:
                    System.out.print("New Silver Price: ");
                    event.setSilverPrice(scnr.nextDouble());
                    scnr.nextLine();
                    break;
                case 8:
                    System.out.print("New Bronze Price: ");
                    event.setBronzePrice(scnr.nextDouble());
                    scnr.nextLine();
                    break;
                case 9:
                    System.out.print("New General Admission Price: ");
                    event.setGeneralAdmissionPrice(scnr.nextDouble());
                    scnr.nextLine();
                    break;
                case 10:
                    boolean done = false;
                    while (!done) {
                        System.out.println("Please Select From the Available Venues:");
                        System.out.println("1. Arena \n2. Stadium \n3. Auditorium \n4. OpenAir");
                        int choice = scnr.next();
                        scnr.nextLine(); // consume newline

                        System.out.print("Enter Venue Name: ");
                        String name = scnr.nextLine();

                        System.out.print("Enter % Seats Unavailable: ");
                        int pctSeatsUnavailable = scnr.nextInt();

                        System.out.print("Enter Capacity: ");
                        int capacity = scnr.nextInt();
                        scnr.nextLine(); // consume newline

                        switch (choice) {
                            case 1:
                                event.setVenue(new Arena(name, pctSeatsUnavailable, capacity));
                                done = true;
                                break;
                            case 2:
                                event.setVenue(new Stadium(name, pctSeatsUnavailable, capacity));
                                done = true;
                                break;
                            case 3:
                                event.setVenue(new Auditorium(name, pctSeatsUnavailable, capacity));
                                done = true;
                                break;
                            case 4:
                                event.setVenue(new OpenAir(name, pctSeatsUnavailable, capacity));
                                done = true;
                                break;
                            default:
                                System.out.println("Invalid selection. Try again.");
                        }
                    }
                    break;

                case 11:
                    System.out.print("New Pct Seats Unavailable: ");
                    event.setPctSeatsUnavailable(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 12:
                    System.out.print("New Venue Type: ");
                    event.setVenueType(scnr.nextLine());
                    break;
                case 13:
                    System.out.print("New Capacity: ");
                    event.setCapacity(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 14:
                    System.out.print("New Cost: ");
                    event.setCost(scnr.nextDouble());
                    scnr.nextLine();
                    break;
                case 15:
                    System.out.print("New VIP Pct: ");
                    event.setVipPct(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 16:
                    System.out.print("New Gold Pct: ");
                    event.setGoldPct(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 17:
                    System.out.print("New Silver Pct: ");
                    event.setSilverPct(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 18:
                    System.out.print("New Bronze Pct: ");
                    event.setBronzePct(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 19:
                    System.out.print("New General Admission Pct: ");
                    event.setGeneralAdmissionPct(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 20:
                    System.out.print("New Reserved Extra Pct: ");
                    event.setReservedExtraPct(scnr.nextInt());
                    scnr.nextLine();
                    break;
                case 21:
                    System.out.print("Fireworks Planned (Yes/No): ");
                    String fw = scnr.nextLine();
                    if (fw.equalsIgnoreCase("No")) {
                        event.setFireworksPlanned("No");
                        event.setFireworksCost(0.0); // auto-clear cost
                    } else if (fw.equalsIgnoreCase("Yes")) {
                        event.setFireworksPlanned("Yes");
                        System.out.print("Enter Fireworks Cost: ");
                        event.setFireworksCost(scnr.nextDouble());
                        scnr.nextLine();
                    } else {
                        System.out.println("Invalid input, try again.");
                    }
                    break;
                case 22:
                    if (!event.getFireworksPlanned().equalsIgnoreCase("Yes")) {
                        System.out.println("This event does not have fireworks. Try again.");
                    } else {
                        System.out.print("New Fireworks Cost: ");
                        event.setFireworksCost(scnr.nextDouble());
                        scnr.nextLine();
                    }
                    break;
                case 23:
                    editing = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
        

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    

    public void deleteEvent(int eventID) {
        if (adminsEvents.containsKey(eventID)) {
            adminsEvents.remove(eventID);
            System.out.println("Event with ID " + eventID + " has been deleted.");
        } else {
            System.out.println("Event ID not found.");
        }
    }
}
}
