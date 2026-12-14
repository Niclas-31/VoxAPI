package de.niclasl.voxapi.herobrines_world.structure;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public record StructureDefinition(Identifier structureId, ResourceKey<Level> dimension, boolean enabled) {
}