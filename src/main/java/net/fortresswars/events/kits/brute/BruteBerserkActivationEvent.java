package net.fortresswars.events.kits.brute;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.events.FortressWarsCancellableEvent;

public class BruteBerserkActivationEvent extends FortressWarsCancellableEvent {

    private final FortressWarsPlayer player;
    private final int berserkStacks;

    public BruteBerserkActivationEvent(FortressWarsPlayer player, int berserkStacks) {
        this.player = player;
        this.berserkStacks = berserkStacks;
    }

    public FortressWarsPlayer getPlayer() {
        return player;
    }

    public int getBerserkStacks() {
        return berserkStacks;
    }
}
