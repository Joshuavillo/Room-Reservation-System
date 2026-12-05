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
        return getRatePerNight() * nights;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();
        System.out.println("Private Swimming Pool: " + (hasPrivatePool ? "Yes" : "No"));
        System.out.println("King-Size Bed: " + (hasKingSizeBed ? "Yes" : "No"));
        System.out.println("Separate Living Area: " + (hasLivingArea ? "Yes" : "No"));
    }
}