package de.niclasl.voxapi.core;

import de.niclasl.voxapi.config.ConfigModule;
import de.niclasl.voxapi.core.module.ModuleManager;
import de.niclasl.voxapi.network.NetworkModule;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;

public final class VoxAPICore {

    private static final ModuleManager MODULE_MANAGER = new ModuleManager();

    private static boolean initialized = false;

    public static void initialize(IEventBus modEventBus, ModContainer modContainer) {
        if (initialized) {
            return;
        }

        VoxAPILogger.info("Initializing {}...", VoxAPIInfo.getModName());

        MODULE_MANAGER.registerModule(new ConfigModule());
        MODULE_MANAGER.registerModule(new NetworkModule());

        MODULE_MANAGER.initializeModules(modEventBus, modContainer);

        initialized = true;

        VoxAPILogger.info("{} ({}) successfully initialized!", VoxAPIInfo.getModName(), VoxAPIInfo.getModId());
    }

    public static ModuleManager getModuleManager() {
        return MODULE_MANAGER;
    }

    public static boolean isInitialized() {
        return initialized;
    }
}