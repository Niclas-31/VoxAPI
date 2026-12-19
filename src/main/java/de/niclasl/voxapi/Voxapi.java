package de.niclasl.voxapi;

import de.niclasl.voxapi.core.VoxAPICore;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(VoxAPI.MOD_ID)
public class VoxAPI {
    public static final String MOD_ID = "voxapi";

    public VoxAPI(IEventBus modEventBus, ModContainer modContainer) {
        VoxAPICore.initialize(modEventBus, modContainer);
    }
}