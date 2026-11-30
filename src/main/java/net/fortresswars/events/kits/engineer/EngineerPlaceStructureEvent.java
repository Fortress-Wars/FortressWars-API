package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.kits.engineer.EngineerStructure;

public class EngineerPlaceStructureEvent extends EngineerStructureEvent {
    public EngineerPlaceStructureEvent(FortressWarsEntity entity, EngineerStructure block) {
        super(entity, block);
    }
}
