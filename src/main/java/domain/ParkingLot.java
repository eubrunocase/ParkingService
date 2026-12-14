package domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public record ParkingLot(UUID id, String name, List<SpotStatus.ParkingSpot> spots) {
    public ParkingLot { spots = List.copyOf(spots); }

    public List<SpotStatus.ParkingSpot> freeSpots() {
        return spots.stream().filter(SpotStatus.ParkingSpot::isFree).toList();
    }
    public Optional<SpotStatus.ParkingSpot> firstFreeSpot() {
        return spots.stream().filter(SpotStatus.ParkingSpot::isFree).findFirst();
    }
}
