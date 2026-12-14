package domain;

import java.util.Objects;

public record Vehicle(String plate) {
    public Vehicle {
        Objects.requireNonNull(plate, "plate é obrigatória");
        plate = plate.trim().toUpperCase();
        if (!plate.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
            throw new IllegalArgumentException("Placa inválida: " + plate);
        }
    }
}
