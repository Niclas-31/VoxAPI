package de.niclasl.voxapi.core.module;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;

public interface APIModule {

    String getId();

    String getName();

    void initialize(IEventBus modEventBus, ModContainer modContainer);
}