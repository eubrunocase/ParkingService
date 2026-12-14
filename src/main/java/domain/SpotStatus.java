package domain;

import java.util.UUID;

public sealed interface SpotStatus permits SpotStatus.Free, SpotStatus.Occupied {

    public record Free() implements SpotStatus{}
    public record Occupied(UUID sessionId) implements SpotStatus{}

    public record ParkingSpot(UUID id, String code, SpotStatus status) {
        public boolean isFree() { return status instanceof Free; }

        public String describe() {
            return switch (status) {
                case Free f -> "Vaga " + code + " livre";
                case Occupied(var sessionId) -> "Vaga " + code + ": ocupada (" + sessionId + ")";
            };
        }
    }

}
