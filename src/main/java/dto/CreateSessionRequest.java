package dto;

import java.util.UUID;

public record CreateSessionRequest(String plate, UUID spotId) {
}
