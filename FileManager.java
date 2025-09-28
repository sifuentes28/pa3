
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.events.Event;

public class FileManager {

    private String customerListPath = "CustomerListPA1(Sheet1).csv";
    private String eventListPath = "EventListPA1(Sheet1).csv";
    private String eventAdminPath = "EventAdmin.csv";

    public FileManager() {
    }

    // ===== Customers =====
    public List<Customer> readCustomers() {
        List<Customer> customers = new ArrayList<>();
        String line = "";

        try (BufferedReader br = new BufferedReader(new FileReader(this.customerListPath))) {
            line = br.readLine(); // do nothing and skip header
            while ((line = br.readLine()) != null) {

                if (!(line.trim().isEmpty() || line.startsWith(","))) {
                    String[] values = line.split(","); // get line and split then add to Sport list if valid

                    customers.add(new Customer(
                            values[1], // firstName
                            values[2], // lastName
                            values[6], // username
                            values[7], // password
                            Integer.parseInt(values[0]), // id
                            Double.parseDouble(values[3]), // moneyAvailable
                            Integer.parseInt(values[4]), // concertsPurchased
                            Boolean.parseBoolean(values[5]) // hasMembership
                    ));

                }
            }

        } catch (Exception e) {
            // no csv or csv empty 
            System.err.println("Error reading from CSV file or is empty:  ");
            e.printStackTrace();

        }
        return customers;

    }

    public void writeCustomers(List<Customer> customers) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(customerListPath, false))) {
            // Write header
            bw.write("ID,First Name,Last Name,Money Available,Concerts Purchased,TicketMiner Membership,Username,Password");
            bw.newLine();

            // Write each customer
            for (Customer c : customers) {
                bw.write(
                        c.getId() + ","
                        + c.getFirstName() + ","
                        + c.getLastName() + ","
                        + c.getMoneyAvailable() + ","
                        + c.getConcertsPurchased() + ","
                        + c.getHasMembership() + ","
                        + c.getUsername() + ","
                        + c.getPassword()
                );
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ===== Event Admins =====
    public List<EventAdmin> readEventAdmins() {
        List<EventAdmin> admins = new ArrayList<>();
        String line = "";

        try (BufferedReader br = new BufferedReader(new FileReader(eventAdminPath))) {
            line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                if (!(line.trim().isEmpty() || line.startsWith(","))) {
                    String[] values = line.split(",");

                    admins.add(new EventAdmin(
                            values[1], // firstName
                            values[2], // lastName
                            values[3], // username
                            values[4], // password
                            Integer.parseInt(values[0]) // id
                    ));
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading EventAdmin CSV: ");
            e.printStackTrace();
        }

        return admins;
    }

    public void writeEventAdmins(List<EventAdmin> admins) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(eventAdminPath, false))) {
            // Write header
            bw.write("ID,First Name,Last Name,Username,Password");
            bw.newLine();

            // Write each admin
            for (EventAdmin admin : admins) {
                bw.write(
                        admin.getId() + ","
                        + admin.getFirstName() + ","
                        + admin.getLastName() + ","
                        + admin.getUsername() + ","
                        + admin.getPassword()
                );
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing EventAdmin CSV: ");
            e.printStackTrace();
        }
    }

    // ===== Events =====
    public List<Event> readEvents() {
    

    ... } 
    public void writeEvents(List<Event> events) {
    

... }


}
