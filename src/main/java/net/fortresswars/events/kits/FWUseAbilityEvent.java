package net.fortresswars.events.kits;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.core.entities.InteractAction;
import net.fortresswars.core.kits.abilities.AbilityID;
import net.fortresswars.events.FortressWarsCancellableEvent;

public class FWUseAbilityEvent extends FortressWarsCancellableEvent {

    private final FortressWarsPlayer player;
    private final AbilityID abilityID;
    private final InteractAction action;

    public FWUseAbilityEvent(FortressWarsPlayer player, AbilityID abilityID, InteractAction action) {
        this.player = player;
        this.abilityID = abilityID;
        this.action = action;
    }

    public FortressWarsPlayer getPlayer() {
        return player;
    }

    public AbilityID getAbilityID() {
        return abilityID;
    }

    public InteractAction getAction() {
        return action;
    }
}
