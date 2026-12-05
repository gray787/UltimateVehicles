package com.ultimatevehicles.vehicle;

import java.util.Objects;

/**
 * Data-only vehicle descriptor for the initial project foundation.
 * Physics, entity registration, and model rendering are implemented in
 * subsequent milestones.
 */
public record VehicleDefinition(
        String id,
        String displayName,
        VehicleCategory category,
        double maxSpeed,
        double fuelCapacity
) {
    public VehicleDefinition {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(category, "category");

        if (id.isBlank() || displayName.isBlank()) {
            throw new IllegalArgumentException("Vehicle id and name cannot be blank.");
        }
        if (maxSpeed <= 0 || fuelCapacity < 0) {
            throw new IllegalArgumentException("Vehicle speed must be positive and fuel cannot be negative.");
        }
    }
}
