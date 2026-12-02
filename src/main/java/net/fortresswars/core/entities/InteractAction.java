package net.fortresswars.core.entities;

import org.jetbrains.annotations.NotNull;

public enum InteractAction {
    LEFT_CLICK_BLOCK(InteractActionType.LEFT_CLICK),
    LEFT_CLICK_ENTITY(InteractActionType.LEFT_CLICK),
    LEFT_CLICK_AIR(InteractActionType.LEFT_CLICK),
    RIGHT_CLICK_BLOCK(InteractActionType.RIGHT_CLICK),
    RIGHT_CLICK_ENTITY(InteractActionType.RIGHT_CLICK),
    RIGHT_CLICK_AIR(InteractActionType.RIGHT_CLICK),
    PHYSICAL(InteractActionType.PHYSICAL);

    private final @NotNull InteractActionType type;

    InteractAction(@NotNull InteractActionType type) {
        this.type = type;
    }

    public @NotNull InteractActionType getType() {
        return type;
    }

    public static InteractAction from(String action) {
        try {
            return InteractAction.valueOf(action);
        } catch (IllegalArgumentException | NullPointerException e) {
            return null;
        }
    }
}
