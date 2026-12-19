package de.niclasl.voxapi.registry;

import de.niclasl.voxapi.network.payload.NetworkPacket;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.Objects;

public final class NetworkRegistry {

    private final PayloadRegistrar registrar;

    public NetworkRegistry(PayloadRegistrar registrar) {
        this.registrar = Objects.requireNonNull(registrar, "PayloadRegistrar cannot be null!");
    }

    public <T extends NetworkPacket> NetworkRegistry registerToServer(NetworkPacket.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec, IPayloadHandler<T> handler) {
        registrar.playToServer(type, codec, handler);
        return this;
    }

    public <T extends NetworkPacket> NetworkRegistry registerToClient(NetworkPacket.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec, IPayloadHandler<T> handler) {
        registrar.playToClient(type, codec, handler);
        return this;
    }

    public <T extends NetworkPacket> NetworkRegistry registerBidirectional(NetworkPacket.Type<T> type, StreamCodec<? super RegistryFriendlyByteBuf, T> codec, IPayloadHandler<T> serverHandler) {
        registrar.playBidirectional(type, codec, serverHandler);
        return this;
    }
}