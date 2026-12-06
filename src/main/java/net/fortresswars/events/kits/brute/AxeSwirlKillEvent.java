package net.fortresswars.events.kits.brute;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.events.FortressWarsEvent;

public class AxeSwirlKillEvent extends FortressWarsEvent {

    private final FortressWarsPlayer killer;
    private final FortressWarsPlayer eliminated;
    private final int swirlKills;

    public AxeSwirlKillEvent(FortressWarsPlayer killer, FortressWarsPlayer eliminated, int swirlKills) {
        this.killer = killer;
        this.eliminated = eliminated;
        this.swirlKills = swirlKills;
    }

    public FortressWarsPlayer getKiller() {
        return killer;
    }

    public FortressWarsPlayer getEliminated() {
        return eliminated;
    }

    public int getSwirlKills() {
        return swirlKills;
    }
}
