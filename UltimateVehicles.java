package com.ultimatevehicles;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class UltimateVehicles implements ModInitializer {
    public static final String MOD_ID = "ultimatevehicles";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Ultimate Vehicles is initializing.");
        VehicleCatalog.logCatalogSummary();
    }
}
