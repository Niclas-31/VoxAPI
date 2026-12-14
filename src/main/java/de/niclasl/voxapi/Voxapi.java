package de.niclasl.voxapi;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(VoxAPI.MOD_ID)
public class VoxAPI {
    public static final String MOD_ID = "voxapi";
    public static final Logger LOGGER = LogUtils.getLogger();

    public VoxAPI(IEventBus modEventBus, ModContainer modContainer) {
        LOGGER.info("VoxAPI is initializing!");
    }
}