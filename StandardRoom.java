public class StandardRoom extends Room {
    private boolean hasBalcony;

    public StandardRoom(int roomNumber, int capacity, int ratePerNight, boolean hasBalcony) {
        super(roomNumber, "Standard", capacity, ratePerNight, "Vacant");
        this.hasBalcony = hasBalcony;
    }

    public boolean hasBalcony() {
        return hasBalcony;
    }

    @Override
    public double computeCost(int nights) {
        if (hasBalcony == true) {
            return getRatePerNight() + 50 * nights;
        } else {
            return getRatePerNight() * nights;
        }
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();
        System.out.println("With Balcony: " + (hasBalcony ? "Yes" : "No"));
    }

}
