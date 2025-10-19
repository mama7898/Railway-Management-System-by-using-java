import java.util.ArrayList;
import java.util.Scanner;

class Train {
    int trainNumber;
    String trainName;
    String source;
    String destination;
    int totalSeats;
    int availableSeats;

    Train(int trainNumber, String trainName, String source, String destination, int totalSeats) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    void displayInfo() {
        System.out.println("Train No: " + trainNumber +
                " | Name: " + trainName +
                " | From: " + source + " -> To: " + destination +
                " | Seats Available: " + availableSeats + "/" + totalSeats);
    }

    boolean bookSeat(int numberOfSeats) {
        if (availableSeats >= numberOfSeats) {
            availableSeats -= numberOfSeats;
            return true;
        }
        return false;
    }
}

class Passenger {
    String name;
    int age;
    String gender;

    Passenger(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    void displayPassenger() {
        System.out.println("Name: " + name + " | Age: " + age + " | Gender: " + gender);
    }
}

class Booking {
    Passenger passenger;
    Train train;
    int seatsBooked;

    Booking(Passenger passenger, Train train, int seatsBooked) {
        this.passenger = passenger;
        this.train = train;
        this.seatsBooked = seatsBooked;
    }

    void displayBooking() {
        System.out.println("\nBooking Confirmation:");
        passenger.displayPassenger();
        System.out.println("Train: " + train.trainName + " (" + train.trainNumber + ")");
        System.out.println("Seats Booked: " + seatsBooked);
    }
}

public class RailwayManagementSystem {
    static ArrayList<Train> trains = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initTrains();
        while (true) {
            System.out.println("\n===== Railway Management System =====");
            System.out.println("1. View Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> viewTrains();
                case 2 -> bookTicket();
                case 3 -> viewAllBookings();
                case 4 -> {
                    System.out.println("Thank you for using the system.");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void initTrains() {
        trains.add(new Train(101, "Padma Express", "Dhaka", "Rajshahi", 100));
        trains.add(new Train(102, "Subarna Express", "Dhaka", "Chittagong", 120));
        trains.add(new Train(103, "Lalmoni Express", "Dhaka", "Lalmonirhat", 80));
    }

    static void viewTrains() {
        System.out.println("\nAvailable Trains:");
        for (Train t : trains) {
            t.displayInfo();
        }
    }

    static void bookTicket() {
        viewTrains();
        System.out.print("Enter train number to book: ");
        int trainNum = sc.nextInt();
        Train selectedTrain = null;
        for (Train t : trains) {
            if (t.trainNumber == trainNum) {
                selectedTrain = t;
                break;
            }
        }

        if (selectedTrain == null) {
            System.out.println("Train not found.");
            return;
        }

        System.out.print("Enter number of seats to book: ");
        int seats = sc.nextInt();
        sc.nextLine();

        if (selectedTrain.bookSeat(seats)) {
            System.out.print("Enter Passenger Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();

            Passenger passenger = new Passenger(name, age, gender);
            Booking booking = new Booking(passenger, selectedTrain, seats);
            bookings.add(booking);
            booking.displayBooking();
        } else {
            System.out.println("Sorry! Not enough seats available.");
        }
    }

    static void viewAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : bookings) {
            b.displayBooking();
        }
    }
}
