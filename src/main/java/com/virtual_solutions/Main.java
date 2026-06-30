import com.virtual_solutions.Ticket;
import com.virtual_solutions.TicketManager;

import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final TicketManager manager = new TicketManager();

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("========= Virtual Solutions Call Center =========");
        System.out.println("            Ticketing System");

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    createTicket();
                    break;
                case 2:
                    viewAllTickets();
                    break;
                case 3:
                    viewTicketById();
                    break;
                case 4:
                    updateTicket();
                    break;
                case 5:
                    deleteTicket();
                    break;
                case 6:
                    searchTickets();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-7.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n-------------------- MENU --------------------");
        System.out.println("1. Create ticket");
        System.out.println("2. View all tickets");
        System.out.println("3. View ticket by ID");
        System.out.println("4. Update ticket");
        System.out.println("5. Delete ticket");
        System.out.println("6. Search tickets");
        System.out.println("7. Exit");
        System.out.println("----------------------------------------------");
    }

    private static void createTicket() {
        System.out.println("\n--- Create New Ticket ---");
        String name = readNonEmpty("Customer name: ");
        String contact = readNonEmpty("Contact info (phone/email): ");
        String category = readNonEmpty("Category: ");
        String description = readNonEmpty("Description of issue: ");

        Ticket ticket = manager.createTicket(name, contact, category, description);
        System.out.println("Ticket created with ID #" + ticket.getId() + ".");
    }

    private static void viewAllTickets() {
        System.out.println("\n--- All Tickets ---");
        Collection<Ticket> all = manager.getAllTickets();
        if (all.isEmpty()) {
            System.out.println("No tickets in the system.");
            return;
        }
        System.out.println("ID    | Customer        | Category     | Status       | Priority");
        for (Ticket ticket : all) {
            System.out.println(ticket.summary());
        }
    }

    private static void viewTicketById() {
        int id = readInt("Enter ticket ID: ");
        Ticket ticket = manager.getTicket(id);
        if (ticket == null) {
            System.out.println("No ticket found with ID #" + id + ".");
        } else {
            System.out.println(ticket);
        }
    }

    private static void updateTicket() {
        int id = readInt("Enter ticket ID to update: ");
        Ticket ticket = manager.getTicket(id);
        if (ticket == null) {
            System.out.println("No ticket found with ID #" + id + ".");
            return;
        }

        System.out.println("Current details:");
        System.out.println(ticket);
        System.out.println("Leave a field blank to keep its current value.");

        String status = readChoiceOrBlank(
                "New status (OPEN / IN_PROGRESS / RESOLVED): ",
                "OPEN", "IN_PROGRESS", "RESOLVED");
        String priority = readChoiceOrBlank(
                "New priority (LOW / MEDIUM / HIGH): ",
                "LOW", "MEDIUM", "HIGH");

        System.out.print("Additional comments (blank to keep current): ");
        String commentsLine = input.nextLine().trim();
        String comments = commentsLine.isEmpty() ? null : commentsLine;

        manager.updateTicket(id, status, priority, comments);
        System.out.println("Ticket #" + id + " updated.");
    }

    private static void deleteTicket() {
        int id = readInt("Enter ticket ID to delete: ");
        if (manager.deleteTicket(id)) {
            System.out.println("Ticket #" + id + " deleted.");
        } else {
            System.out.println("No ticket found with ID #" + id + ".");
        }
    }

    private static void searchTickets() {
        System.out.println("\n--- Search Tickets ---");
        System.out.println("1. By customer name");
        System.out.println("2. By category");
        System.out.println("3. By status");
        int choice = readInt("Search by: ");

        String field;
        switch (choice) {
            case 1:
                field = "name";
                break;
            case 2:
                field = "category";
                break;
            case 3:
                field = "status";
                break;
            default:
                System.out.println("Invalid search option.");
                return;
        }

        String value = readNonEmpty("Enter search text: ");
        List<Ticket> results = manager.search(field, value);
        if (results.isEmpty()) {
            System.out.println("No matching tickets found.");
            return;
        }
        System.out.println("Found " + results.size() + " ticket(s):");
        System.out.println("ID    | Customer        | Category     | Status       | Priority");
        for (Ticket ticket : results) {
            System.out.println(ticket.summary());
        }
    }

    // ---------- input helpers ----------

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    /** Reads one of the allowed values (case-insensitive), or null if left blank. */
    private static String readChoiceOrBlank(String prompt, String... allowed) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                return null;
            }
            for (String option : allowed) {
                if (option.equalsIgnoreCase(line)) {
                    return option;
                }
            }
            System.out.println("Invalid value. Allowed: " + String.join(", ", allowed));
        }
    }
}