package de.niclasl.voxapi.herobrines_world.boss;

import net.minecraft.server.level.ServerLevel;

@FunctionalInterface
public interface BossFactory {

    IBoss create(ServerLevel level);
}