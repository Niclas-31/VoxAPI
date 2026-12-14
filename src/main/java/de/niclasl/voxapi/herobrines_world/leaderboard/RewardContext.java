package de.niclasl.voxapi.herobrines_world.leaderboard;

import net.minecraft.server.level.ServerPlayer;

public record RewardContext(ServerPlayer player, int rank) {}