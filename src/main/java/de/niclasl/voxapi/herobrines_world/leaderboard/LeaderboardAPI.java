package de.niclasl.voxapi.herobrines_world.leaderboard;

import java.util.List;
import java.util.UUID;

public interface LeaderboardAPI {
    List<LeaderboardEntry> getTop(int limit);

    int getRank(UUID player);
}