package net.fortresswars.events.kits.aquaman;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.events.FortressWarsCancellableEvent;
import org.bukkit.entity.Trident;

public class AquamanTridentHitEvent extends FortressWarsCancellableEvent {

    private final FortressWarsPlayer aquaman;
    private final FortressWarsEntity entityHit;
    private final Trident trident;
    private final double distance;
    private final boolean isOneWithTheSeaActive;

    public AquamanTridentHitEvent(FortressWarsPlayer aquaman, FortressWarsEntity entityHit, Trident trident, double distance, boolean isOneWithTheSeaActive) {
        this.aquaman = aquaman;
        this.entityHit = entityHit;
        this.trident = trident;
        this.distance = distance;
        this.isOneWithTheSeaActive = isOneWithTheSeaActive;
    }

    public FortressWarsPlayer getAquaman() {
        return aquaman;
    }

    public FortressWarsEntity getEntity() {
        return entityHit;
    }

    public Trident getTrident() {
        return trident;
    }

    public double getDistance() {
        return distance;
    }

    public boolean isOneWithTheSeaActive() {
        return isOneWithTheSeaActive;
    }
}
