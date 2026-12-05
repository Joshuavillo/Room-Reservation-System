public class DeluxeRoom extends Room {
    private String hasBreakfast;

    public DeluxeRoom(int roomNumber, int capacity, int ratePerNight, String hasBreakfast) {
        super(roomNumber, "Deluxe", capacity, ratePerNight, "Vacant");
        this.hasBreakfast = hasBreakfast;
    }

    public String getBreakfast() {
        return hasBreakfast;
    }

    public String setBreakfast() {
        return hasBreakfast;
    }

    @Override
    public double computeCost(int nights) {
        return getRatePerNight() * nights;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();
        System.out.println("With Breakfast.");
    }

}
