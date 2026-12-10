
public abstract class Room implements Reservable {
    private int roomNumber;
    private String roomType;
    private int capacity;
    private int ratePerNight;
    private String status;

    // Constructor
    public Room(int roomNumber, String roomType, int capacity, int ratePerNight, String status) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = status;
    }

    // Getters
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

    // Setter
    public void setStatus(String status) {
        this.status = status;
    }

    // Reservation methods
    @Override
    public void reserve() {
        status = "Reserved";
        System.out.println("Room " + roomNumber + " has been reserved.");
    }

    @Override
    public void cancelReservation() {
        status = "Vacant";
        System.out.println("Reservation for room " + roomNumber + " has been cancelled.");
    }

    public abstract double computeCost(int nights);

    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Capacity: " + capacity);
        System.out.println("Rate per Night: " + ratePerNight);
        System.out.println("Status: " + status);
    }
}
