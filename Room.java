public abstract class Room {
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

    // getters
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

    public void setStatus(String status) {
        this.status = status;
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