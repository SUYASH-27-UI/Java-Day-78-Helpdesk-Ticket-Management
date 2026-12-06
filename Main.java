
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Scanner;

class Ticket {
    int id;
    String title;
    int priority;

    Ticket(int id, String title, int priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
    }

    String getPriorityName() {
        switch (priority) {
            case 1:
                return "High";
            case 2:
                return "Medium";
            case 3:
                return "Low";
            default:
                return "Unknown";
        }
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static int nextId = 101;

    static PriorityQueue<Ticket> tickets =
        new PriorityQueue<>(
            Comparator.comparingInt((Ticket t) -> t.priority)
                      .thenComparingInt(t -> t.id)
        );

    static void addTicket() {
        System.out.print("Enter ticket title: ");
        String title = sc.nextLine();

        System.out.println("1. High");
        System.out.println("2. Medium");
        System.out.println("3. Low");

        System.out.print("Select priority: ");
        int priority = Integer.parseInt(sc.nextLine());

        if (priority < 1 || priority > 3) {
            System.out.println("Invalid priority!");
            return;
        }

        Ticket ticket = new Ticket(nextId++, title, priority);
        tickets.add(ticket);

        System.out.println(
            "Ticket created successfully! ID: " + ticket.id
        );
    }

    static void viewTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No pending tickets.");
            return;
        }

        PriorityQueue<Ticket> copy =
            new PriorityQueue<>(tickets);

        System.out.println("\n===== PENDING TICKETS =====");

        while (!copy.isEmpty()) {
            Ticket t = copy.poll();

            System.out.println(
                "ID: " + t.id +
                " | Title: " + t.title +
                " | Priority: " + t.getPriorityName()
            );
        }
    }

    static void processTicket() {
        if (tickets.isEmpty()) {
            System.out.println("No tickets to process.");
            return;
        }

        Ticket ticket = tickets.poll();

        System.out.println("\nTicket processed successfully!");
        System.out.println("Ticket ID: " + ticket.id);
        System.out.println("Title: " + ticket.title);
        System.out.println(
            "Priority: " + ticket.getPriorityName()
        );
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HELP DESK SYSTEM =====");
            System.out.println("1. Create Ticket");
            System.out.println("2. View Pending Tickets");
            System.out.println("3. Process Next Ticket");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    addTicket();
                    break;

                case 2:
                    viewTickets();
                    break;

                case 3:
                    processTicket();
                    break;

                case 4:
                    System.out.println("Exiting Help Desk System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
