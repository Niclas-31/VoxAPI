package de.niclasl.voxapi.herobrines_world.event;

import net.minecraft.core.BlockPos;
import net.neoforged.bus.api.Event;

import java.util.UUID;

public class StructureLoadEvent extends Event {

    private final UUID structureId;
    private final BlockPos position;

    public StructureLoadEvent(UUID structureId, BlockPos position) {
        this.structureId = structureId;
        this.position = position;
    }

    public UUID getStructureId() {
        return structureId;
    }

    public BlockPos getPosition() {
        return position;
    }

    public static class Pre extends StructureLoadEvent {
        public Pre(UUID structureId, BlockPos position) {
            super(structureId, position);
        }
    }

    public static class Post extends StructureLoadEvent {
        public Post(UUID structureId, BlockPos position) {
            super(structureId, position);
        }
    }
}