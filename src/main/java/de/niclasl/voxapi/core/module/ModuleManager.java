package de.niclasl.voxapi.core.module;

import de.niclasl.voxapi.core.VoxAPILogger;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModuleManager {

    private final Map<String, APIModule> modules = new LinkedHashMap<>();

    private boolean initialized = false;

    public void registerModule(APIModule module) {
        if (initialized) {
            throw new IllegalStateException("Cannot register modules after initialization!");
        }

        if (modules.containsKey(module.getId())) {
            throw new IllegalArgumentException("Module with ID '" + module.getId() + "' is already registered!");
        }

        modules.put(module.getId(), module);

        VoxAPILogger.info("Registered module: {} ({})", module.getName(), module.getId());
    }

    public void initializeModules(IEventBus modEventBus, ModContainer modContainer) {
        if (initialized) {
            return;
        }

        VoxAPILogger.info("Initializing {} API modules...", modules.size());

        for (APIModule module : modules.values()) {
            VoxAPILogger.info("Initializing module: {}", module.getName());

            try {
                module.initialize(modEventBus, modContainer);
            } catch (RuntimeException exception) {
                VoxAPILogger.error("Failed to initialize module {}: {}", module.getId(), exception.getMessage());

                throw new IllegalStateException("Failed to initialize VoxAPI module: " + module.getId(), exception);
            }
        }

        initialized = true;

        VoxAPILogger.info("All API modules initialized successfully!");
    }

    public boolean isInitialized() {
        return initialized;
    }

    public int getModuleCount() {
        return modules.size();
    }
}