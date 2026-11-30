package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.core.entities.InteractAction;
import net.fortresswars.core.kits.abilities.resources.ResourceAbility;
import net.fortresswars.core.kits.engineer.EngineerStructure;
import net.fortresswars.events.entities.FortressWarsPlayerEvent;
import org.bukkit.event.Cancellable;

public class EngineerWrenchInteractEvent extends FortressWarsPlayerEvent implements Cancellable {

    private final EngineerStructure structure;
    private final InteractAction action;
    private boolean isCancelled;
    private final ResourceAbility resourceAbility;

    public EngineerWrenchInteractEvent(FortressWarsPlayer player, EngineerStructure structure, InteractAction action, ResourceAbility resourceAbility) {
        super(player);
        this.structure = structure;
        this.action = action;
        this.resourceAbility = resourceAbility;
    }

    public EngineerStructure getStructure() {
        return structure;
    }

    public InteractAction getAction() {
        return action;
    }

    @Override
    public boolean isCancelled() {
        return isCancelled;
    }

    @Override
    public void setCancelled(boolean isCancelled) {
        this.isCancelled = isCancelled;
    }

    public ResourceAbility getResourceAbility() {
        return resourceAbility;
    }
}
