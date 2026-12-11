package net.fortresswars.events.kits.engineer;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.kits.engineer.EngineerTeleporter;
import net.fortresswars.events.FortressWarsEvent;
import org.bukkit.Location;

public class EngineerTeleportEvent extends FortressWarsEvent {

    private final EngineerTeleporter teleporter;
    private final FortressWarsEntity fwe;
    private final Location from;
    private final Location to;

    public EngineerTeleportEvent(EngineerTeleporter teleporter, FortressWarsEntity fwe, Location from, Location to) {
        this.teleporter = teleporter;
        this.fwe = fwe;
        this.from = from;
        this.to = to;
    }

    public EngineerTeleporter getTeleporter() {
        return teleporter;
    }

    public FortressWarsEntity getEntity() {
        return fwe;
    }

    public Location getFrom() {
        return from;
    }

    public Location getTo() {
        return to;
    }

}
