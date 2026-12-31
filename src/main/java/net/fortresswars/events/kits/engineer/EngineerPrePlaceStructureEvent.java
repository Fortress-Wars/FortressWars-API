package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.kits.abilities.AbilityID;
import net.fortresswars.events.FortressWarsCancellableEvent;
import org.bukkit.Location;
import org.bukkit.block.BlockFace;
import org.jetbrains.annotations.NotNull;

public class EngineerPrePlaceStructureEvent extends FortressWarsCancellableEvent {

    private final @NotNull FortressWarsEntity entity;
    private final @NotNull Location location;
    private final @NotNull AbilityID abilityID;
    private @NotNull BlockFace blockFace;

    public EngineerPrePlaceStructureEvent(@NotNull FortressWarsEntity placer, @NotNull Location location, @NotNull AbilityID abilityID, @NotNull BlockFace blockFace) {
        this.entity = placer;
        this.location = location;
        this.abilityID = abilityID;
        this.blockFace = blockFace;
    }

    public @NotNull FortressWarsEntity getEntity() {
        return entity;
    }

    public @NotNull Location getLocation() {
        return location;
    }

    public @NotNull AbilityID getAbilityID() {
        return abilityID;
    }

    public @NotNull BlockFace getBlockFace() {
        return blockFace;
    }

    public void setBlockFace(@NotNull BlockFace blockFace) {
        this.blockFace = blockFace;
    }
}

