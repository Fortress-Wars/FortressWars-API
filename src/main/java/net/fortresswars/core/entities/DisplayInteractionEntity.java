package net.fortresswars.core.entities;

import net.fortresswars.core.data.PersistentData;
import net.fortresswars.core.data.PersistentDataKey;
import net.fortresswars.helpers.EntityHelper;
import org.bukkit.Location;
import org.bukkit.Tag;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Interaction;
import org.bukkit.util.BoundingBox;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class DisplayInteractionEntity {

    private final @NotNull BlockDisplay display;
    private final @NotNull Interaction interaction;

    /**
     * @throws IllegalArgumentException if the block has no collision shape and is not a pressure plate
     */
    public DisplayInteractionEntity(@NotNull Location location, @NotNull BlockData blockData, @NotNull BlockFace facing) {
        final var alignBase = computeBaseAlignment(facing);
        final var bounds = calculateInteractionBounds(blockData, location, alignBase);
        this.display = createDisplay(location, blockData, alignBase);
        this.interaction = createInteractionEntity(location, bounds);
    }

    private Quaternionf computeBaseAlignment(@NotNull BlockFace blockFace) {
        final var localBaseDir = new Vector3f(0f, -1f, 0f);
        final var targetBaseDir = new Vector3f(
                -blockFace.getModX(),
                -blockFace.getModY(),
                -blockFace.getModZ()
        );

        if (targetBaseDir.lengthSquared() < 1e-6f) {
            targetBaseDir.set(0f, -1f, 0f);
        } else {
            targetBaseDir.normalize();
        }

        return new Quaternionf().rotationTo(localBaseDir, targetBaseDir);
    }

    private BlockDisplay createDisplay(@NotNull Location location, @NotNull BlockData blockData, @NotNull Quaternionf alignBase) {
        final var world = location.getWorld();
        return world.spawn(location, BlockDisplay.class, (entity -> {
            entity.setBlock(blockData);
            final var transform = new Matrix4f()
                    .translate(0.5f, 0.5f, 0.5f)
                    .rotate(alignBase)
                    .translate(-0.5f, -0.5f, -0.5f);
            entity.setTransformationMatrix(transform);
        }));
    }

    /**
     * Creates an interaction entity enclosing the displayed block's collision shape, or the default pressure plate shape.
     * Interaction entities have a square horizontal footprint, so rotated shapes may have extra space.
     */
    private Interaction createInteractionEntity(@NotNull Location location, BoundingBox bounds) {
        final var spawnLocation = location.clone().add(bounds.getCenterX(), bounds.getMinY(), bounds.getCenterZ());
        return display.getWorld().spawn(spawnLocation, Interaction.class, interaction -> {
            interaction.setInteractionWidth((float) Math.max(bounds.getWidthX(), bounds.getWidthZ()));
            interaction.setInteractionHeight((float) bounds.getHeight());
            interaction.setResponsive(true);
            PersistentData.setProperty(interaction, PersistentDataKey.HIT,1, null);
        });
    }

    private static BoundingBox calculateInteractionBounds(BlockData blockData, Location location, Quaternionf alignBase) {
        final BoundingBox localBounds;
        if (Tag.PRESSURE_PLATES.isTagged(blockData.getMaterial())) {
            localBounds = new BoundingBox(1d / 16, 0, 1d / 16, 15d / 16, 1d / 16, 15d / 16);
        } else {
            final var boxes = blockData.getCollisionShape(location).getBoundingBoxes().iterator();
            if (!boxes.hasNext()) {
                throw new IllegalArgumentException("Block has no collision shape: " + blockData.getAsString());
            }
            localBounds = boxes.next().clone();
            boxes.forEachRemaining(localBounds::union);
        }
        return calculateInteractionBounds(localBounds, alignBase);
    }

    static BoundingBox calculateInteractionBounds(BoundingBox localBounds, Quaternionf alignBase) {
        final var xAxis = new Vector3f((float) localBounds.getWidthX() / 2f, 0f, 0f).rotate(alignBase);
        final var yAxis = new Vector3f(0f, (float) localBounds.getHeight() / 2f, 0f).rotate(alignBase);
        final var zAxis = new Vector3f(0f, 0f, (float) localBounds.getWidthZ() / 2f).rotate(alignBase);
        final var center = new Vector3f((float) localBounds.getCenterX() - 0.5f,
                (float) localBounds.getCenterY() - 0.5f, (float) localBounds.getCenterZ() - 0.5f)
                .rotate(alignBase).add(0.5f, 0.5f, 0.5f);

        float halfX = Math.abs(xAxis.x) + Math.abs(yAxis.x) + Math.abs(zAxis.x);
        float halfY = Math.abs(xAxis.y) + Math.abs(yAxis.y) + Math.abs(zAxis.y);
        float halfZ = Math.abs(xAxis.z) + Math.abs(yAxis.z) + Math.abs(zAxis.z);
        return new BoundingBox(center.x - halfX, center.y - halfY, center.z - halfZ,
                center.x + halfX, center.y + halfY, center.z + halfZ);
    }

    /**
     * Teleport the interaction to the destination while preserving the display's positional offset.
     * @param destination the interaction entity's destination
     */
    public boolean teleport(@NotNull Location destination) {
        final var offset = this.display.getLocation().toVector().subtract(this.interaction.getLocation().toVector());
        if (!EntityHelper.teleport(this.interaction, destination)) return false;
        final var displayDestination = this.interaction.getLocation().add(offset);
        return EntityHelper.teleport(this.display, displayDestination);
    }

    public void delete() {
        this.display.remove();
        this.interaction.remove();
    }

    public @NotNull BlockDisplay getDisplay() {
        return display;
    }

    public @NotNull Interaction getInteraction() {
        return interaction;
    }
}
