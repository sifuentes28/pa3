
import java.util.Scanner;

/*
 * Adrian Sifuentes 09-27-2025 CS 3331 Programming Assignment 1
 * lab description: TicketMiner is a console-based ticketing system that allows User to login, create a new account and allow user to purchase tickets.
 * Also it allows Admin to log in, create a new account, add events, edit events, and delete events. It also allows them to view their own events while running the systems, i did not put to save and write the admins events in a csv or txt
 * Honesty Statement: I have completed this work entirely on my own. I have not used any outside sources such as peers, experts, or online sources to complete this work. Ai was used to speed up my coding in terms of writing simple setters and getters, but the logic and structure of the code was written by me. 
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TicketMiner tm = new TicketMiner();
        tm.loadData();

        Logger logger = Logger.getInstance();

        System.out.println("===== Welcome to TicketMiner =====");

        boolean running = true;
        while (running) {
            System.out.println("\nPlease choose a login role below or EXIT:");
            System.out.println("1. Customer Login");
            System.out.println("2. Event Admin Login");
            System.out.println("3. Create Customer Account");
            System.out.println("4. Create Event Admin Account");
            System.out.println("EXIT");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": // Customer Login
                    System.out.print("Enter username: ");
                    String custUser = scanner.nextLine().trim();
                    System.out.print("Enter password: ");
                    String custPass = scanner.nextLine().trim();

                    Customer customer = tm.loginCustomer(custUser, custPass);
                    if (customer != null) {
                        customerMenu(scanner, tm, customer);
                    } else {
                        System.out.println("Login failed. Try again.");
                        logger.log(custUser, "Customer login failed");
                    }
                    break;

                case "2": // Admin Login
                    System.out.print("Enter username: ");
                    String adminUser = scanner.nextLine().trim();
                    System.out.print("Enter password: ");
                    String adminPass = scanner.nextLine().trim();

                    EventAdmin admin = tm.loginAdmin(adminUser, adminPass);
                    if (admin != null) {
                        adminMenu(scanner, tm, admin);
                    } else {
                        System.out.println("Login failed. Try again.");
                        logger.log(adminUser, "Admin login failed");
                    }
                    break;

                case "3": // Create Customer
                    boolean continueLoop = true;
                    double money = 0.0;

                    while (continueLoop) {
                        System.out.print("Enter first name: ");
                        String cfName = scanner.nextLine().trim();

                        System.out.print("Enter last name: ");
                        String clName = scanner.nextLine().trim();

                        System.out.print("Choose username: ");
                        String cuName = scanner.nextLine().trim();

                        System.out.print("Choose password: ");
                        String cPass = scanner.nextLine().trim();

                        System.out.print("How much money do you want to add to your account? ex. 100.00: ");
                        String cMoneyIn = scanner.nextLine().trim();

                        System.out.print("Would you like to Enroll in our Early Notice Event Program at no cost? (y/n): ");
                        String cIsMember = scanner.nextLine().trim().toLowerCase();

                        try {
                            // Validate money

                            money = Double.parseDouble(String.format("%.2f", cMoneyIn));

                            // Validate yes/no
                            if (!cIsMember.equals("y") && !cIsMember.equals("n")) {
                                System.out.println("Invalid input. Please enter only 'y' or 'n'.");
                                continue; // restart loop
                            }

                            boolean hasMembership = cIsMember.equals("y");

                            // Input is valid, exit loop at the end
                            continueLoop = false;

                            // Create the customer
                            int custId = tm.getCustomers().size();
                            Customer newCustomer = new Customer(cfName, clName, cuName, cPass, custId, money, 0, hasMembership);
                            tm.getCustomers().put(cuName, newCustomer);
                            System.out.println("Customer account created successfully with balance $" + money
                                    + (hasMembership ? " [Membership Enrolled]" : " [No Membership]"));

                        } catch (NumberFormatException e) {
                            // Invalid money input, restart loop
                            System.out.println("Invalid input. Please enter a valid number like 5 or 1000.00.");
                        }
                    }
                    break;

                case "4": // Create Admin
                    System.out.print("Enter first name: ");
                    String afName = scanner.nextLine().trim();
                    System.out.print("Enter last name: ");
                    String alName = scanner.nextLine().trim();
                    System.out.print("Choose username: ");
                    String auName = scanner.nextLine().trim();
                    System.out.print("Choose password: ");
                    String aPass = scanner.nextLine().trim();

                    int adminId = tm.getAdmins().size() + 1;
                    EventAdmin newAdmin = new EventAdmin(afName, alName, auName, aPass, adminId);
                    tm.getAdmins().put(auName, newAdmin);
                    System.out.println("Admin account created successfully.");
                    logger.log(auName, "Admin account created");
                    break;

                case "EXIT": // Exit
                    tm.saveData();
                    System.out.println("Goodbye!");
                    logger.log("SYSTEM", "Program exited and data saved");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    // ===== CUSTOMER MENU =====
    private static void customerMenu(Scanner scanner, TicketMiner tm, Customer customer) {
        boolean loggedIn = true;
        Logger logger = Logger.getInstance();

        logger.log(customer.getUsername(), "Logged in as Customer");

        while (loggedIn) {
            System.out.println("\n===== Customer Menu =====");
            System.out.println("1. View Events");
            System.out.println("2. Purchase Tickets");
            System.out.println("3. View My Invoices");
            System.out.println("4. Logout");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    for (Event e : tm.getEvents().values()) {
                        System.out.println(e);
                    }
                    logger.log(customer.getUsername(), "Viewed all events");
                    break;

                case "2":
                    try {
                        System.out.print("Enter Event ID: ");
                        int eventId = Integer.parseInt(scanner.nextLine().trim());

                        if (eventId < 0 || eventId > tm.getEvents().size()) {
                            System.out.println("Invalid Event ID.");
                            logger.log(customer.getUsername(), "Attempted purchase with invalid event ID " + eventId);
                            break;
                        }

                        Event event = tm.getEvents().get(eventId);

                        // Print all ticket prices for the chosen event
                        System.out.println("Ticket Prices for " + event.getName() + ":");
                        System.out.println("VIP: $" + event.getVipPrice());
                        System.out.println("Gold: $" + event.getGoldPrice());
                        System.out.println("Silver: $" + event.getSilverPrice());
                        System.out.println("Bronze: $" + event.getBronzePrice());
                        System.out.println("General Admission: $" + event.getGeneralAdmissionPrice());

                        System.out.print("Enter Ticket Type (vip/gold/silver/bronze/ga): ");
                        String type = scanner.nextLine().trim();

                        System.out.print("Enter Quantity (1–6): ");
                        int qty = Integer.parseInt(scanner.nextLine().trim());

                        Invoice inv = tm.purchase(customer, event, type, qty);
                        System.out.println("Purchase successful:\n" + inv);
                        logger.log(customer.getUsername(), "Purchased " + qty + " " + type + " tickets for event " + event.getName());

                    } catch (NumberFormatException nfe) {
                        System.out.println("Invalid number input. Please try again.");
                        logger.log(customer.getUsername(), "Invalid numeric input: " + nfe.getMessage());

                    } catch (InvalidTicketQuantityException e) {
                        System.out.println("Error: " + e.getMessage());
                        logger.log(customer.getUsername(), "Failed purchase - invalid quantity: " + e.getMessage());

                    } catch (InvalidTicketTypeException e) {
                        System.out.println("Error: " + e.getMessage());
                        logger.log(customer.getUsername(), "Failed purchase - invalid ticket type: " + e.getMessage());

                    } catch (InsufficientFundsException e) {
                        System.out.println("Error: " + e.getMessage());
                        logger.log(customer.getUsername(), "Failed purchase - insufficient funds: " + e.getMessage());

                    } catch (Exception e) {
                        System.out.println("Unexpected error: " + e.getMessage());
                        logger.log(customer.getUsername(), "Unexpected error: " + e.getMessage());
                    }
                    break;

                case "3":
                    if (customer.getInvoices().isEmpty()) {
                        System.out.println("No invoices found.");
                    } else {
                        for (Invoice inv : customer.getInvoices()) {
                            System.out.println(inv);
                        }
                    }
                    logger.log(customer.getUsername(), "Viewed invoices");
                    break;

                case "4":
                    loggedIn = false;
                    System.out.println("Logged out.");
                    logger.log(customer.getUsername(), "Logged out");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ===== ADMIN MENU =====
    private static void adminMenu(Scanner scanner, TicketMiner tm, EventAdmin admin) {
        boolean loggedIn = true;
        Logger logger = Logger.getInstance();

        logger.log(admin.getUsername(), "Logged in as Admin");

        while (loggedIn) {
            System.out.println("\n===== Admin Menu =====");
            System.out.println("1. View All Events");
            System.out.println("2. View My Events");
            System.out.println("3. Add Event");
            System.out.println("4. Edit My Event");
            System.out.println("5. Delete My Event");
            System.out.println("6. Logout");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    admin.viewEvents(tm.getEvents());
                    logger.log(admin.getUsername(), "Viewed all events");
                    break;

                case "2":
                    admin.viewMyEvents();
                    logger.log(admin.getUsername(), "Viewed their events");
                    break;

                case "3":
                    try {
                        admin.addEvent(tm.getEvents());
                        logger.log(admin.getUsername(), "Added a new event");
                    } catch (InvalidEventTypeException e) {
                        System.out.println("Error: " + e.getMessage());
                        logger.log(admin.getUsername(), "Failed to add event - invalid type: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number input. Please try again.");
                        logger.log(admin.getUsername(), "Failed to add event - invalid number input");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                        logger.log(admin.getUsername(), "Failed to add event - invalid input: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Unexpected error while adding event: " + e.getMessage());
                        logger.log(admin.getUsername(), "Unexpected add event error: " + e.getMessage());
                    }
                    break;

                case "4":
                    try {
                        System.out.print("Enter Event ID to edit: ");
                        int editId = Integer.parseInt(scanner.nextLine().trim());
                        admin.editMyEvent(editId);
                        logger.log(admin.getUsername(), "Edited event ID " + editId);
                    } catch (InvalidEventIDException e) {
                        System.out.println("Error: " + e.getMessage());
                        logger.log(admin.getUsername(), "Failed to edit event: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number input. Please enter a valid event ID.");
                        logger.log(admin.getUsername(), "Failed to edit - invalid event ID input");
                    }
                    break;

                case "5":
                    try {
                        System.out.print("Enter Event ID to delete: ");
                        int delId = Integer.parseInt(scanner.nextLine().trim());
                        admin.deleteMyEvent(delId, tm.getEvents());
                        logger.log(admin.getUsername(), "Deleted event ID " + delId);
                    } catch (InvalidEventIDException e) {
                        System.out.println("Error: " + e.getMessage());
                        logger.log(admin.getUsername(), "Failed to delete event: " + e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number input. Please enter a valid event ID.");
                        logger.log(admin.getUsername(), "Failed to delete - invalid event ID input");
                    }
                    break;

                case "6":
                    loggedIn = false;
                    System.out.println("Logged out.");
                    logger.log(admin.getUsername(), "Logged out");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
