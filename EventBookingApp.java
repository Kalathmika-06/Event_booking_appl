import java.util.Scanner;

class Event {
    String name;
    String type;
    String date;
    int seats;
    int price;

    Event(String name, String type, String date, int seats, int price) {
        this.name = name;
        this.type = type;
        this.date = date;
        this.seats = seats;
        this.price = price;
    }

    void display() {
        System.out.println("Event: " + name);
        System.out.println("Type: " + type);
        System.out.println("Date: " + date);
        System.out.println("Seats Available: " + seats);
        System.out.println("Amount: Rs." + price);
        System.out.println("------------------------");
    }
}

public class EventBookingApp {

    static Event[] events = {
            new Event("Rock Night", "Music", "2025-12-20", 50, 500),
            new Event("Jazz Evening", "Music", "2025-12-22", 30, 400),
            new Event("Guitar Workshop", "Instrument", "2025-12-25", 20, 700),
            new Event("Piano Masterclass", "Instrument", "2025-12-28", 10, 900)
    };

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n==== Event Booking System ====");
            System.out.println("1. View All Events");
            System.out.println("2. Search Event by Date");
            System.out.println("3. Search Event by Type");
            System.out.println("4. Search Event by Seat Availability");
            System.out.println("5. Book Event");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();   // consume newline

            switch (choice) {
                case 1:
                    viewAllEvents();
                    break;
                case 2:
                    System.out.print("Enter date (yyyy-mm-dd): ");
                    searchByDate(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Enter event type (Music/Instrument/...): ");
                    searchByType(sc.nextLine());
                    break;
                case 4:
                    System.out.print("Enter minimum seats required: ");
                    searchBySeats(sc.nextInt());
                    break;
                case 5:
                    System.out.print("Enter event name to book: ");
                    bookEvent(sc.nextLine());
                    break;
                case 6:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }

    // Display all events
    static void viewAllEvents() {
        for (Event e : events) {
            e.display();
        }
    }

    // Search by date
    static void searchByDate(String date) {
        boolean found = false;
        for (Event e : events) {
            if (e.date.equalsIgnoreCase(date)) {
                e.display();
                found = true;
            }
        }
        if (!found) System.out.println("No events found for this date.");
    }

    // Search by type
    static void searchByType(String type) {
        boolean found = false;
        for (Event e : events) {
            if (e.type.equalsIgnoreCase(type)) {
                e.display();
                found = true;
            }
        }
        if (!found) System.out.println("No events found of this type.");
    }

    // Search by seats
    static void searchBySeats(int minSeats) {
        boolean found = false;
        for (Event e : events) {
            if (e.seats >= minSeats) {
                e.display();
                found = true;
            }
        }
        if (!found) System.out.println("No events with enough seats.");
    }

    // Book Event
    static void bookEvent(String name) {
        for (Event e : events) {
            if (e.name.equalsIgnoreCase(name)) {
                if (e.seats > 0) {
                    e.seats--;
                    System.out.println("Booking successful! Remaining seats: " + e.seats);
                } else {
                    System.out.println("Sorry, no seats available.");
                }
                return;
            }
        }
        System.out.println("Event not found.");
    }
}
