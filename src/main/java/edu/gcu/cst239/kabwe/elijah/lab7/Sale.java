package edu.gcu.cst239.kabwe.elijah.lab7;

/**
 * Immutable sales record referencing a catalog item by ID.
 */
public record Sale(
        int id,
        int itemId,
        int units,
        String note) {
}
