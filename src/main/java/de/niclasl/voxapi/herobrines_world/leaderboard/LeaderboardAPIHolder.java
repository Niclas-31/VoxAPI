package de.niclasl.voxapi.herobrines_world.leaderboard;

public class LeaderboardAPIHolder {

    private static LeaderboardAPI INSTANCE;

    public static void init(LeaderboardAPI api) {
        INSTANCE = api;
    }

    public static LeaderboardAPI get() {
        return INSTANCE;
    }
}