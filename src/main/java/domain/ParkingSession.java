package domain;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record ParkingSession(UUID id, Vehicle vehicle, UUID spotId,
                             Instant entryAt, Instant exitAt) {
    public ParkingSession {
        Objects.requireNonNull(id); Objects.requireNonNull(vehicle);
        Objects.requireNonNull(spotId); Objects.requireNonNull(entryAt);
        if (exitAt != null && exitAt.isBefore(entryAt))
            throw new IllegalArgumentException("Saída anterior á entrada");
    }

    public static ParkingSession open(Vehicle v, UUID spotId, Clock clock) {
        return new ParkingSession(UUID.randomUUID(), v, spotId, clock.instant(), null);
    }

    public boolean isOpen() {
        return exitAt == null;
    }

    public ParkingSession close(Clock clock) {
        if(!isOpen()) throw new IllegalStateException("State já encerrada");
        return new ParkingSession(id, vehicle, spotId, entryAt, clock.instant());
    }

    public Duration duration(Clock clock) {
        return Duration.between(entryAt, isOpen() ? clock.instant() : exitAt);
    }

}
