package net.fortresswars.events.kits.brute;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.events.FortressWarsEvent;

public class BruteBerserkExpiresEvent extends FortressWarsEvent {

    private final FortressWarsPlayer player;

    public BruteBerserkExpiresEvent(FortressWarsPlayer player) {
        this.player = player;
    }

    public FortressWarsPlayer getPlayer() {
        return player;
    }
}
