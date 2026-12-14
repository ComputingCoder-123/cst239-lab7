package edu.gcu.cst239.kabwe.elijah.lab7;

import java.math.BigDecimal;

/**
 * Immutable catalog product record used by collection and Stream examples.
 */
public record CatalogItem(
        int id,
        String name,
        String category,
        BigDecimal unitPrice,
        int stock) {
}
