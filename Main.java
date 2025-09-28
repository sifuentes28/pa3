
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TicketMiner tm = new TicketMiner();
        tm.loadData();

        System.out.println("Welcome to TicketMiner!");

        boolean running = true;

        while (true) {
            System.out.println("Please chose login role below: ");
            System.out.println("1. Customer");
            System.out.println("2. Event Admin");
            System.out.println("3. Exit");
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":

                    break;
                default:
                    throw new AssertionError();
            }

        }

    }

}
