package net.fortresswars.events.kits.porcupine;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.events.FortressWarsEvent;

public class QuillKillEvent extends FortressWarsEvent {

    private final FortressWarsPlayer killer;
    private final FortressWarsPlayer eliminated;
    private final int volleyKills;

    public QuillKillEvent(FortressWarsPlayer killer, FortressWarsPlayer eliminated, int volleyKills) {
        this.killer = killer;
        this.eliminated = eliminated;
        this.volleyKills = volleyKills;
    }

    public FortressWarsPlayer getKiller() {
        return killer;
    }

    public FortressWarsPlayer getEliminated() {
        return eliminated;
    }

    public int getVolleyKills() {
        return volleyKills;
    }
}
