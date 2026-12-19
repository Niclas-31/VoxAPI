package de.niclasl.voxapi.config;

import de.niclasl.voxapi.core.VoxAPILogger;
import de.niclasl.voxapi.core.module.APIModule;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;

public final class ConfigModule implements APIModule {

    @Override
    public String getId() {
        return "config";
    }

    @Override
    public String getName() {
        return "Config";
    }

    @Override
    public void initialize(IEventBus modEventBus, ModContainer modContainer) {
        VoxAPILogger.info("Config module initialized!");
    }
}