package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.kits.engineer.EngineerStructure;

public class EngineerRepairStructureEvent extends EngineerStructureEvent {

    private final int repairAmount;
    private final int metalAmount;

    public EngineerRepairStructureEvent(FortressWarsEntity entity, EngineerStructure structure, int repairAmount, int metalAmount) {
        super(entity, structure);
        this.repairAmount = repairAmount;
        this.metalAmount = metalAmount;
    }

    public int getRepairAmount() {
        return repairAmount;
    }

    public int getMetalAmount() {
        return metalAmount;
    }
}
