package dto;

import domain.ParkingSession;
import java.time.Instant;
import java.util.UUID;

public record SessionResponse(UUID id, String plate, UUID spotId,
                              Instant entryAt, Instant exitAt, boolean open) {
    public static SessionResponse from(ParkingSession s) {
        return new SessionResponse(s.id(), s.vehicle().plate(), s.spotId(),
                s.entryAt(), s.exitAt(), s.isOpen());
    }
}
