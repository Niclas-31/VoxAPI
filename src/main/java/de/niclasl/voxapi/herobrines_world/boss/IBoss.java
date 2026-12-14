package de.niclasl.voxapi.herobrines_world.boss;

public interface IBoss {

    BossType getBossType();

    void setContext(BossContext bossContext);

    BossContext getContext();
}