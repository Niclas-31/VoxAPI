package de.niclasl.voxapi.config;

import de.niclasl.voxapi.core.VoxAPILogger;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.Objects;

public final class VoxAPIConfig {

    public static void register(ModContainer modContainer, ModConfig.Type type, ModConfigSpec spec) {
        Objects.requireNonNull(modContainer, "ModContainer cannot be null!");
        Objects.requireNonNull(type, "Config type cannot be null!");
        Objects.requireNonNull(spec, "Config spec cannot be null!");

        modContainer.registerConfig(type, spec);

        VoxAPILogger.info("Registered config for mod '{}' with type '{}'.", modContainer.getModId(), type);
    }

    public static void register(ModContainer modContainer, ModConfig.Type type, ModConfigSpec spec, String fileName) {
        Objects.requireNonNull(modContainer, "ModContainer cannot be null!");
        Objects.requireNonNull(type, "Config type cannot be null!");
        Objects.requireNonNull(spec, "Config spec cannot be null!");
        Objects.requireNonNull(fileName, "File name cannot be null!");

        modContainer.registerConfig(type, spec, fileName);

        VoxAPILogger.info("Registered config '{}' for mod '{}'.", fileName, modContainer.getModId());
    }
}