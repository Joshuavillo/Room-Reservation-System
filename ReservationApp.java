import java.util.Scanner;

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

        int choice = 0;

        while (choice != 4) {
            System.out.println("\n================================");
            System.out.println("    ROOM RESERVATION SYSTEM");
            System.out.println("================================");
            System.out.println("[1] View Rooms");
            System.out.println("[2] Reserve Room");
            System.out.println("[3] Cancel Reservation");
            System.out.println("[4] Exit");
            System.out.println("================================");
            System.out.print("\nEnter your choice: ");
            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("\nROOM LIST");
                System.out.println("-----------------------------------------------------------------------------");
                System.out.println("Room      Type           Capacity   Rate / Night       Status       Guest");
                System.out.println("-----------------------------------------------------------------------------");
                for (Room room : rooms) {
                    room.displayRoomRow();
                }
                System.out.println("-----------------------------------------------------------------------------");

            } else if (choice == 2) {
                System.out.println("\n========== ROOM RESERVATION ==========");
                System.out.println("-----------------------------------------------------------------------------");
                System.out.println("Room      Type           Capacity   Rate / Night       Status       Guest");
                System.out.println("-----------------------------------------------------------------------------");
                for (Room room : rooms) {
                    room.displayRoomRow();
                }
                System.out.println("-----------------------------------------------------------------------------");

                Room selectedRoom = null;
                while (selectedRoom == null) {
                    System.out.print("\nEnter room number: ");
                    int roomNumber = scanner.nextInt();

                    for (Room room : rooms) {
                        if (room.getRoomNumber() == roomNumber) {
                            selectedRoom = room;
                        }
                    }

                    if (selectedRoom == null) {
                        System.out.println("Room not found.");
                    }
                }
                scanner.nextLine();

                if (selectedRoom.getStatus().equals("Reserved")) {
                    System.out.println("This room is already reserved.");
                } else {
                    String customerName = "";
                    while (customerName.isEmpty()) {
                        System.out.print("Enter customer name: ");
                        customerName = scanner.nextLine().trim();
                        if (customerName.isEmpty()) {
                            System.out.println("Customer name cannot be blank.");
                        }
                    }

                    int guests = 0;
                    while (guests < 1 || guests > selectedRoom.getCapacity()) {
                        System.out.print("Enter number of guests: ");
                        guests = scanner.nextInt();
                        if (guests < 1 || guests > selectedRoom.getCapacity()) {
                            System.out
                                    .println("Number of guests must be from 1 to " + selectedRoom.getCapacity() + ".");
                        }
                    }

                    int nights = 0;
                    while (nights < 1) {
                        System.out.print("Enter number of nights: ");
                        nights = scanner.nextInt();
                        if (nights < 1) {
                            System.out.println("Number of nights must be at least 1.");
                        }
                    }

                    double totalCost = selectedRoom.computeCost(nights);
                    double roomCost = (double) selectedRoom.getRatePerNight() * nights;

                    selectedRoom.setGuestName(customerName);
                    selectedRoom.reserve();

                    System.out.println("\n-------- RESERVATION RECEIPT --------");
                    System.out.println("Guest: " + selectedRoom.getGuestName());
                    System.out
                            .println("Room: " + selectedRoom.getRoomNumber() + " (" + selectedRoom.getRoomType() + ")");
                    System.out.println("Guests: " + guests);
                    System.out.println("Nights: " + nights);
                    System.out.println("Rate per night: PHP " + selectedRoom.getRatePerNight());
                    System.out.println("Room cost:      PHP " + roomCost);
                    System.out.println("------------------------------------");
                    System.out.println("TOTAL:          PHP " + totalCost);
                    System.out.println("Status: " + selectedRoom.getStatus());
                    System.out.println("------------------------------------");
                }

            } else if (choice == 3) {
                System.out.println("\n========== CANCEL RESERVATION ==========");
                System.out.print("Enter room number: ");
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
                } else if (!selectedRoom.getStatus().equals("Reserved")) {
                    System.out.println("This room has no reservation to cancel.");
                } else {
                    selectedRoom.cancelReservation();
                }

            } else if (choice == 4) {
                System.out.println("Thank you!");

            } else {
                System.out.println("Invalid choice. Please choose from 1 to 4.");
            }
        }

        scanner.close();
    }
}
