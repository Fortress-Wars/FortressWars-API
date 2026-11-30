package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.kits.engineer.EngineerStructure;
import net.fortresswars.events.FortressWarsCancellableEvent;

public class EngineerStructureEvent extends FortressWarsCancellableEvent {

    private final FortressWarsEntity involvedEntity;
    private final EngineerStructure structure;

    public EngineerStructureEvent(FortressWarsEntity involvedEntity, EngineerStructure structure) {
        this.involvedEntity = involvedEntity;
        this.structure = structure;
    }

    /**
     * Get the involved entity in this event.
     * @return fortress wars entity
     */
    public FortressWarsEntity getEntity() {
        return involvedEntity;
    }

    /**
     * Get the engineer structure involved in this event.
     * @return the engineer structure
     */
    public EngineerStructure getStructure() {
        return structure;
    }
}
