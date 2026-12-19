package de.niclasl.voxapi.herobrines_world.leaderboard;

import java.util.UUID;

public record LeaderboardEntry(UUID uuid, String playerName, int value, int value1) {
}