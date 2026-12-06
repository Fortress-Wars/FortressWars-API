package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.kits.abilities.AbilityID;
import net.fortresswars.events.FortressWarsCancellableEvent;
import org.bukkit.Location;

public class EngineerPrePlaceStructureEvent extends FortressWarsCancellableEvent {

    private final FortressWarsEntity entity;
    private final Location location;
    private final AbilityID abilityID;

    public EngineerPrePlaceStructureEvent(FortressWarsEntity placer, Location location, AbilityID abilityID) {
        this.entity = placer;
        this.location = location;
        this.abilityID = abilityID;
    }

    public FortressWarsEntity getEntity() {
        return entity;
    }

    public Location getLocation() {
        return location;
    }

    public AbilityID getAbilityID() {
        return abilityID;
    }
}

