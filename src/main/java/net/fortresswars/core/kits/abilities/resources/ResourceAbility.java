package net.fortresswars.core.kits.abilities.resources;

import net.fortresswars.core.kits.abilities.PassiveAbility;
import net.fortresswars.core.statistics.FWStat;
import net.kyori.adventure.text.format.TextColor;

public interface ResourceAbility extends PassiveAbility {

    /**
     * Get the current number of resource;
     * @return double resources
     */
    double getResources();

    /**
     * Get the maximum number of resources
     * @return double max resources
     */
    double getMaxResources();

    /**
     * Add resources
     * @param amount number to add
     * @return number of resources actually added
     */
    double add(double amount);

    /**
     * Remove resources
     * @param amount number to remove
     * @return number of resources actually removed
     */
    double remove(double amount);

    /**
     * Empties the resource
     * @return the number of resources removed
     */
    double empty();

    /**
     * Fills the resource
     * @return the number of resources added
     */
    double fill();

    /**
     * Get if the resources is at the max capacity
     * @return true if full, false otherwise
     */
    boolean isFull();

    /**
     * Get if the resources is empty
     * @return true if empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Check if there is enough resources available
     * @param amount number of resources to check by
     * @return true if enough resources, false otherwise
     */
    boolean hasEnough(double amount);

    /**
     * Get the color to display the resource in the action bar
     * @return TextColor color
     */
    TextColor getResourceDisplayColor();

    /**
     * Register a hook to listen for changes in the resource ability
     * @param resourceAbilityHook The hook to register
     */
    void registerHook(ResourceAbilityHook resourceAbilityHook);

    /**
     * Get the ID of the stat for consuming this resource
     * @return The stat property, this can be null.
     */
    FWStat getResourcesConsumeStatID();
}
