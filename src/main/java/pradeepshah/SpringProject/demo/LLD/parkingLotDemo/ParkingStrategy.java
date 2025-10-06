package pradeepshah.SpringProject.demo.LLD.parkingLotDemo;

public interface ParkingStrategy {
    public ParkingSpot find(VehicleType type, ParkingLevel level);
}
