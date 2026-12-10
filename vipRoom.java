public class vipRoom extends Room {

    private boolean hasPrivatePool;
    private boolean hasKingSizeBed;
    private boolean hasLivingArea;

    public vipRoom(int roomNumber, int capacity, int ratePerNight,
            boolean hasPrivatePool, boolean hasKingSizeBed, boolean hasLivingArea) {
        super(roomNumber, "VIP", capacity, ratePerNight, "Vacant");
        this.hasPrivatePool = hasPrivatePool;
        this.hasKingSizeBed = hasKingSizeBed;
        this.hasLivingArea = hasLivingArea;
    }

    public boolean hasPrivatePool() {
        return hasPrivatePool;
    }

    public boolean hasKingSizeBed() {
        return hasKingSizeBed;
    }

    public boolean hasLivingArea() {
        return hasLivingArea;
    }

    @Override
    public double computeCost(int nights) {
        return (double) getRatePerNight() * nights;
    }

    @Override
    public void displayRoomDetails() {
        String amenities = "";
        if (hasPrivatePool) {
            amenities += "pool, ";
        }
        if (hasKingSizeBed) {
            amenities += "king-size bed, ";
        }
        if (hasLivingArea) {
            amenities += "living area, ";
        }

        if (amenities.isEmpty()) {
            System.out.println("  " + getRoomNumber() + ": No extra amenities");
        } else {
            System.out.println("  " + getRoomNumber() + ": "
                    + amenities.substring(0, amenities.length() - 2) + " included");
        }
    }
}
