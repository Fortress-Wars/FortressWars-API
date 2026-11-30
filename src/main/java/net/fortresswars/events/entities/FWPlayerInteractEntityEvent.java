package net.fortresswars.events.entities;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.core.entities.InteractAction;
import net.fortresswars.events.FortressWarsCancellableEvent;
import org.bukkit.inventory.EquipmentSlot;

public class FWPlayerInteractEntityEvent extends FortressWarsCancellableEvent {

    final FortressWarsPlayer player;
    final FortressWarsEntity clicked;
    final EquipmentSlot hand;
    final InteractAction action;

    public FWPlayerInteractEntityEvent(FortressWarsPlayer player, FortressWarsEntity clicked, EquipmentSlot hand, InteractAction action) {
        this.player = player;
        this.clicked = clicked;
        this.hand = hand;
        this.action = action;
    }

    public FortressWarsPlayer getPlayer() {
        return player;
    }

    public FortressWarsEntity getClicked() {
        return clicked;
    }

    public EquipmentSlot getHand() {
        return hand;
    }

    public InteractAction getAction() {
        return action;
    }
}
