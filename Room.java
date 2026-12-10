
public abstract class Room implements Reservable {
    private int roomNumber;
    private String roomType;
    private int capacity;
    private int ratePerNight;
    private String status;
    private String guestName = "";

    public Room(int roomNumber, String roomType, int capacity, int ratePerNight, String status) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = status;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRatePerNight() {
        return ratePerNight;
    }

    public String getStatus() {
        return status;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    @Override
    public void reserve() {
        status = "Reserved";
        System.out.println("Room " + roomNumber + " has been reserved.");
    }

    @Override
    public void cancelReservation() {
        status = "Vacant";
        guestName = "";
        System.out.println("Reservation for room " + roomNumber + " has been cancelled.");
    }

    public abstract double computeCost(int nights);

    public void displayRoomRow() {
        System.out.printf("%-10d %-15s %-10d %-15d %-12s %-20s%n",
                roomNumber, roomType, capacity, ratePerNight, status, guestName);
    }

    public abstract void displayRoomDetails();
}
