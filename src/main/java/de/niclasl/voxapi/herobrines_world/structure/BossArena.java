package de.niclasl.voxapi.herobrines_world.structure;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.util.List;

public record BossArena(BoundingBox bounds, List<BlockPos> entrancePositions) {

    public static final Codec<BossArena> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.INT.fieldOf("min_x")
                            .forGetter(arena -> arena.bounds.minX()),
                    Codec.INT.fieldOf("min_y")
                            .forGetter(arena -> arena.bounds.minY()),
                    Codec.INT.fieldOf("min_z")
                            .forGetter(arena -> arena.bounds.minZ()),
                    Codec.INT.fieldOf("max_x")
                            .forGetter(arena -> arena.bounds.maxX()),
                    Codec.INT.fieldOf("max_y")
                            .forGetter(arena -> arena.bounds.maxY()),
                    Codec.INT.fieldOf("max_z")
                            .forGetter(arena -> arena.bounds.maxZ()),
                    BlockPos.CODEC.listOf()
                            .fieldOf("entrance_positions")
                            .forGetter(BossArena::entrancePositions)
            ).apply(instance, (minX, minY, minZ, maxX, maxY, maxZ,
                               entrancePositions) ->
                    new BossArena(
                            new BoundingBox(minX, minY, minZ, maxX, maxY, maxZ),
                            entrancePositions
                    )
            ));

    public boolean contains(BlockPos pos) {
        return bounds.isInside(pos);
    }
}