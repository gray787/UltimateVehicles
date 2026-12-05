package com.ultimatevehicles;

import com.ultimatevehicles.vehicle.VehicleCategory;
import com.ultimatevehicles.vehicle.VehicleDefinition;

import java.util.List;

/**
 * Starter content list. These are design entries only, not spawnable vehicles yet.
 * The catalog will become the source for vehicle registration and garage menus.
 */
public final class VehicleCatalog {
    private static final List<VehicleDefinition> STARTER_VEHICLES = List.of(
            new VehicleDefinition("city_sedan", "City Sedan", VehicleCategory.CAR, 0.32, 80),
            new VehicleDefinition("sport_coupe", "Sport Coupe", VehicleCategory.CAR, 0.48, 65),
            new VehicleDefinition("offroad_4x4", "Off-road 4x4", VehicleCategory.CAR, 0.30, 95),
            new VehicleDefinition("pickup_truck", "Pickup Truck", VehicleCategory.CAR, 0.27, 110),
            new VehicleDefinition("speedboat", "Speedboat", VehicleCategory.BOAT, 0.42, 70),
            new VehicleDefinition("luxury_yacht", "Luxury Yacht", VehicleCategory.BOAT, 0.20, 220),
            new VehicleDefinition("propeller_plane", "Propeller Plane", VehicleCategory.AIRCRAFT, 0.70, 160),
            new VehicleDefinition("passenger_jet", "Passenger Jet", VehicleCategory.AIRCRAFT, 1.00, 900),
            new VehicleDefinition("rescue_helicopter", "Rescue Helicopter", VehicleCategory.HELICOPTER, 0.55, 180)
    );

    private VehicleCatalog() {
    }

    public static List<VehicleDefinition> all() {
        return STARTER_VEHICLES;
    }

    public static void logCatalogSummary() {
        long cars = STARTER_VEHICLES.stream()
                .filter(vehicle -> vehicle.category() == VehicleCategory.CAR)
                .count();
        long boats = STARTER_VEHICLES.stream()
                .filter(vehicle -> vehicle.category() == VehicleCategory.BOAT)
                .count();
        long aircraft = STARTER_VEHICLES.stream()
                .filter(vehicle -> vehicle.category() == VehicleCategory.AIRCRAFT
                        || vehicle.category() == VehicleCategory.HELICOPTER)
                .count();

        UltimateVehicles.LOGGER.info(
                "Starter catalog loaded: {} designs ({} cars, {} boats, {} aircraft/helicopters).",
                STARTER_VEHICLES.size(), cars, boats, aircraft
        );
    }
}
