package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.core.kits.engineer.EngineerStructure;
import net.fortresswars.core.kits.engineer.EngineerTeleporter;

public class EngineerPrePlaceTeleporterBlockEvent extends EngineerStructureEvent {

    private EngineerTeleporter teleporterEntrance;
    private EngineerTeleporter teleporterExit;

    public EngineerPrePlaceTeleporterBlockEvent(FortressWarsPlayer user, EngineerStructure structure) {
        super(user, structure);
    }

    public EngineerTeleporter getTeleporterEntrance() {
        return teleporterEntrance;
    }

    public void setEntrance(EngineerTeleporter teleporterEntrance) {
        this.teleporterEntrance = teleporterEntrance;
    }

    public EngineerTeleporter getTeleporterExit() {
        return teleporterExit;
    }

    public void setExit(EngineerTeleporter teleporterExit) {
        this.teleporterExit = teleporterExit;
    }
}
