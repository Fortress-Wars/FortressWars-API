package net.fortresswars.core.entities;

public interface Repairable {

    /**
     * Check if the structure can be repaired
     * @return true if the structure can be repaired, false otherwise
     */
    boolean canBeReRepaired();

    /**
     * Repairs the structure
     * @param amount by which to repair
     * @return the new HP
     */
    double repair(double amount);

    /**
     * Get the health of the structure
     * @return the health of the structure
     */
    double getHealth();

    /**
     * Get the max health of the structure
     * @return the max health of the structure
     */
    double getMaxHealth();

    /**
     * Check if the structure is at max HP
     * @return true if the structure is at max HP, false otherwise
     */
    boolean isAtMaxHP();
}
