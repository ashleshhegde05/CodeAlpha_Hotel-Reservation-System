package pkg;

import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String category;
    boolean booked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.booked = false;
    }
}

public class MyMain {

    static ArrayList<Room> rooms = new ArrayList<>();

    public static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    public static void viewRooms() {
        System.out.println("\nAvailable Rooms:");
        for (Room room : rooms) {
            if (!room.booked) {
                System.out.println("Room " + room.roomNumber + " - " + room.category);
            }
        }
    }

    public static void bookRoom(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber && !room.booked) {
                room.booked = true;
                System.out.println("Room booked successfully!");
                return;
            }
        }
        System.out.println("Room unavailable.");
    }

    public static void cancelBooking(int roomNumber) {
        for (Room room : rooms) {
            if (room.roomNumber == roomNumber && room.booked) {
                room.booked = false;
                System.out.println("Booking cancelled.");
                return;
            }
        }
        System.out.println("No booking found.");
    }

    public static void showBookings() {
        System.out.println("\nBooked Rooms:");
        for (Room room : rooms) {
            if (room.booked) {
                System.out.println("Room " + room.roomNumber + " - " + room.category);
            }
        }
    }

    public static void main(String[] args) {
        initializeRooms();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1) View Rooms");
            System.out.println("2) Book Room");
            System.out.println("3) Cancel Booking");
            System.out.println("4) View Bookings");
            System.out.println("5) Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;

                case 2:
                    System.out.print("Enter room number: ");
                    bookRoom(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter room number: ");
                    cancelBooking(sc.nextInt());
                    break;

                case 4:
                    showBookings();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}