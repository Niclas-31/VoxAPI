package de.niclasl.voxapi.network;

import de.niclasl.voxapi.core.VoxAPILogger;
import de.niclasl.voxapi.core.module.APIModule;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;

public final class NetworkModule implements APIModule {

    @Override
    public String getId() {
        return "network";
    }

    @Override
    public String getName() {
        return "Networking";
    }

    @Override
    public void initialize(IEventBus modEventBus, ModContainer modContainer) {
        VoxAPILogger.info("Networking module initialized!");
    }
}