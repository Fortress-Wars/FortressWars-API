package net.fortresswars.events.kits.brute;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.core.kits.KitDataContainer;
import net.fortresswars.events.FortressWarsCancellableEvent;

public class BruteAxeSwirlEvent extends FortressWarsCancellableEvent {

    private final FortressWarsPlayer player;
    private final KitDataContainer kitDataContainer;

    public BruteAxeSwirlEvent(FortressWarsPlayer player, KitDataContainer kitDataContainer) {
        this.player = player;
        this.kitDataContainer = kitDataContainer;
    }

    public FortressWarsPlayer getPlayer() {
        return player;
    }

    public KitDataContainer getKitDataContainer() {
        return kitDataContainer;
    }
}
