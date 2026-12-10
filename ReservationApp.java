
import java.util.*;

public class ReservationApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Room[] rooms = {
                new StandardRoom(101, 2, 1500, true),
                new StandardRoom(102, 3, 1800, false),

                new DeluxeRoom(201, 4, 2800, "Yes"),
                new DeluxeRoom(202, 3, 3200, "Yes"),

                new vipRoom(301, 5, 5000, true, true, true),
                new vipRoom(302, 6, 5500, true, true, true)
        };

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("    ROOM RESERVATION SYSTEM");
            System.out.println("================================");
            System.out.println("[1] View Rooms");
            System.out.println("[2] Reserve Room");
            System.out.println("[3] Exit");
            System.out.println("================================");
            System.out.print("\nEnter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Please enter number only.");
                scanner.next();
                System.out.print("\nEnter your choice: ");
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    displayRooms(rooms);
                    break;

                case 2:
                    reserveRoom(scanner, rooms);
                    break;

                case 3:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!, Please Choose again within (1-3)");
                    break;
            }

        } while (choice != 3);

        scanner.close();
    }

    private static void displayRooms(Room[] rooms) {
        System.out.println("\nRoom Number  Capacity  Rate per Night  Status  Type");

        for (Room room : rooms) {
            System.out.println(room.getRoomNumber() + "          " + room.getCapacity()
                    + "         PHP " + room.getRatePerNight() + "        "
                    + room.getStatus() + "  " + room.getRoomType());
        }
    }

    private static void reserveRoom(Scanner scanner, Room[] rooms) {
        System.out.println("\n========== ROOM RESERVATION ==========");

        displayRooms(rooms);

        System.out.print("\nEnter room number: ");
        int roomNumber = scanner.nextInt();

        Room selectedRoom = null;

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room not found.");
            return;
        }

        if (selectedRoom.getStatus().equals("Reserved")) {
            System.out.println("This room is already reserved.");
            return;
        }

        scanner.nextLine();

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter number of guests: ");
        int guests = scanner.nextInt();

        System.out.print("Enter number of nights: ");
        int nights = scanner.nextInt();

        if (guests <= 0 || guests > selectedRoom.getCapacity() || nights <= 0) {
            System.out.println("Invalid guest count or number of nights.");
            return;
        }

        double totalCost = selectedRoom.computeCost(nights);

        selectedRoom.reserve();

        System.out.println("\n========== RESERVATION SUMMARY ==========");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + selectedRoom.getRoomNumber());
        System.out.println("Room Type: " + selectedRoom.getRoomType());
        System.out.println("Number of Guests: " + guests);
        System.out.println("Number of Nights: " + nights);
        System.out.println("Total Cost: PHP " + totalCost);
        System.out.println("Room Status: " + selectedRoom.getStatus());
        System.out.println("=========================================");
    }
}
