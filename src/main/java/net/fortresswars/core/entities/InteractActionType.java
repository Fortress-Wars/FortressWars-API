package net.fortresswars.core.entities;

public enum InteractActionType {
    LEFT_CLICK,
    RIGHT_CLICK,
    PHYSICAL;

    public static InteractActionType from(String action) {
        try {
            return InteractActionType.valueOf(action);
        } catch (IllegalArgumentException | NullPointerException e) {
            return null;
        }
    }
}
