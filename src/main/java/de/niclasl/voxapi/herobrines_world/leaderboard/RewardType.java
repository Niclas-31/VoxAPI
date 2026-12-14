package de.niclasl.voxapi.herobrines_world.leaderboard;

import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public interface RewardType {
    @NotNull Identifier id();

    int priority();

    void apply(RewardContext context, RewardEntry entry);
}