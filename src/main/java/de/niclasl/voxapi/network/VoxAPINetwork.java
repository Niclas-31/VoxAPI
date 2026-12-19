package de.niclasl.voxapi.network;

import de.niclasl.voxapi.registry.NetworkRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

import java.util.Objects;
import java.util.function.Consumer;

public final class VoxAPINetwork {

    public static void registerPayloads(IEventBus modEventBus, String protocolVersion, Consumer<NetworkRegistry> registration) {
        Objects.requireNonNull(modEventBus, "Mod event bus cannot be null!");
        Objects.requireNonNull(protocolVersion, "Protocol version cannot be null!");
        Objects.requireNonNull(registration, "Registration cannot be null!");

        if (protocolVersion.isBlank()) {
            throw new IllegalArgumentException("Protocol version cannot be empty!");
        }

        modEventBus.addListener(
                (RegisterPayloadHandlersEvent event) -> {
                    NetworkRegistry registry = new NetworkRegistry(event.registrar(protocolVersion));

                    registration.accept(registry);
                }
        );
    }
}