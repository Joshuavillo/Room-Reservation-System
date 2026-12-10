public class DeluxeRoom extends Room {
    private String hasBreakfast;

    public DeluxeRoom(int roomNumber, int capacity, int ratePerNight, String hasBreakfast) {
        super(roomNumber, "Deluxe", capacity, ratePerNight, "Vacant");
        this.hasBreakfast = hasBreakfast;
    }

    public String getBreakfast() {
        return hasBreakfast;
    }

    public void setBreakfast(String hasBreakfast) {
        this.hasBreakfast = hasBreakfast;
    }

    @Override
    public double computeCost(int nights) {
        return (double) getRatePerNight() * nights;
    }

    @Override
    public void displayRoomDetails() {
        System.out.println("  " + getRoomNumber() + ": "
                + ("Yes".equalsIgnoreCase(hasBreakfast) ? "Breakfast included" : "No breakfast"));
    }

}
