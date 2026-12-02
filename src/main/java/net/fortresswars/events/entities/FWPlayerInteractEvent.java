package net.fortresswars.events.entities;

import net.fortresswars.core.entities.FortressWarsEntity;
import net.fortresswars.core.entities.FortressWarsPlayer;
import net.fortresswars.core.entities.InteractAction;
import net.fortresswars.core.entities.InteractActionType;
import net.fortresswars.events.FortressWarsCancellableEvent;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

public class FWPlayerInteractEvent extends FortressWarsCancellableEvent {

    private final @NotNull FortressWarsPlayer player;
    private final @NotNull ItemStack item;
    private final @NotNull EquipmentSlot hand;
    private final @NotNull InteractAction action;

    private final @Nullable FortressWarsEntity clicked;
    private final @Nullable BlockFace blockFace;
    private final @Nullable Block block;

    public FWPlayerInteractEvent(@NotNull FortressWarsPlayer player, @Nullable FortressWarsEntity clicked, @Nullable Block block, @Nullable BlockFace blockFace, @NotNull ItemStack item, @NotNull EquipmentSlot hand, @NotNull InteractAction action) {
        this.player = player;
        this.clicked = clicked;
        this.block = block;
        this.blockFace = blockFace;
        this.item = item;
        this.hand = hand;
        this.action = action;
    }

    public FWPlayerInteractEvent(@NotNull FortressWarsPlayer player, @Nullable FortressWarsEntity clicked, @NotNull ItemStack item, @NotNull EquipmentSlot hand, @NotNull InteractAction action) {
        this(player, clicked, null, null, item, hand, action);
    }

    public FWPlayerInteractEvent(@NotNull FortressWarsPlayer player, @Nullable Block block, @Nullable BlockFace blockFace, @NotNull ItemStack item, @NotNull EquipmentSlot hand, @NotNull InteractAction action) {
        this(player, null, block, blockFace, item, hand, action);
    }

    public @NotNull FortressWarsPlayer getPlayer() {
        return player;
    }

    public @Nullable FortressWarsEntity getClicked() {
        return clicked;
    }

    public @NotNull EquipmentSlot getHand() {
        return hand;
    }

    public @NotNull InteractAction getAction() {
        return action;
    }

    public @Nullable Block getBlock() {
        return block;
    }

    public @Nullable BlockFace getBlockFace() {
        return blockFace;
    }

    public @NotNull ItemStack getItem() {
        return item;
    }

    public boolean isClick() {
        final var type = this.action.getType();
        return type == InteractActionType.LEFT_CLICK || type == InteractActionType.RIGHT_CLICK;
    }
}
