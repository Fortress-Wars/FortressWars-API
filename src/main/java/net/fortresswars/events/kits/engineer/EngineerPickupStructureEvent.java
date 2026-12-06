package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.kits.engineer.EngineerStructure;

public class EngineerPickupStructureEvent extends EngineerStructureEvent {

    public EngineerPickupStructureEvent(FortressWarsEntity entity, EngineerStructure structure) {
        super(entity, structure);
    }
}
