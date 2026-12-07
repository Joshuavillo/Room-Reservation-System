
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
                    System.out.println("Reserving room...");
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
        System.out.println("Room Number  Capacity  Rate per Night  Status  Type");

        for (Room room : rooms) {
            System.out.println(room.getRoomNumber() + "          " + room.getCapacity()
                    + "         PHP " + room.getRatePerNight() + "        "
                    + room.getStatus() + "  " + room.getRoomType());
        }
    }
}
