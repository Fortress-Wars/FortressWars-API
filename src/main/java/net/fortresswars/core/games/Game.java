package net.fortresswars.core.games;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.gamerules.Gamerule;
import net.fortresswars.core.games.scores.Score;
import net.fortresswars.core.games.states.EndReason;
import net.fortresswars.core.managers.Enableable;
import net.fortresswars.core.maps.MapDisplayData;
import net.fortresswars.core.player.TeamColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.time.Duration;
import java.util.List;

public interface Game extends Enableable {

    @NotNull World getWorld();

    Gamerule getGamerule();

    FWGameMode getGameMode();

    void addPlayer(@NotNull Player player);

    void removePlayer(@Nullable Player player);

    void end(@NotNull EndReason reason);

    TeamColor getWinningTeam();

    Score getScore();

    int getRespawnTime(FortressWarsEntity fwe);

    void teleportPlayerToSpawn(FortressWarsEntity fwe);

    boolean isInNoBuildZone(Location location);

    boolean isInObjectiveBox(Location location, TeamColor teamColor);

    boolean isInSpawnBox(Location location, TeamColor teamColor);

    boolean isObjectiveBlock(Block block, TeamColor teamColor);

    boolean isAboveObjectiveCeiling(int y);

    boolean isInObjectiveXZValue(Location loc);

    Location getObjectiveLocation(TeamColor team);

    boolean isEntityNearObjective(TeamColor team, boolean isAlly);

    Location getSpawnLocation(TeamColor team);

    Location getRespawnLocation(TeamColor team);

    MapDisplayData getMapDisplayData();

    boolean isInObjectiveRadius(Location location, TeamColor teamColor, int offset);

    boolean isBelowDeathPlane(Location location);

    List<Location> getGateLocations();

    double getObjectiveRadius();

    double getObjectiveCeiling();

    Duration getGameDuration();

    /**
     * Determines if the game enforces a cooldown for changing kits while in combat.
     * @return true if the game enforces a cooldown for changing kits, false otherwise
     */
    boolean isKitChangeCooldownEnforced();

//    void createObjectiveHolograms();
//
//    void updateObjectiveHolograms();
//
//    void deleteObjectiveHolograms();
}
