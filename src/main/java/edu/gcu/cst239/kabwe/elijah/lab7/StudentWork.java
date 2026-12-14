package edu.gcu.cst239.kabwe.elijah.lab7;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Contains student implementations for collection operations and Stream queries.
 */
public final class StudentWork {
    private StudentWork() {
    }

    /**
     * Returns a new list of catalog items ordered by category, descending unit price,
     * and ascending ID without mutating the source list.
     *
     * @param items source catalog items
     * @return sorted list of catalog items
     */
    public static List<CatalogItem> orderedByCategoryPriceAndId(List<CatalogItem> items) {
        List<CatalogItem> copy = new ArrayList<>(items);
        copy.sort(Comparator
                .comparing(CatalogItem::category)
                .thenComparing(Comparator.comparing(CatalogItem::unitPrice).reversed())
                .thenComparingInt(CatalogItem::id));
        return copy;
    }

    /**
     * Builds a map of catalog items indexed by ID using a loop, rejecting duplicate IDs.
     *
     * @param items source catalog items
     * @return map keyed by item ID
     * @throws IllegalStateException if a duplicate item ID is encountered
     */
    public static Map<Integer, CatalogItem> indexByIdUsingLoop(List<CatalogItem> items) {
        Map<Integer, CatalogItem> index = new HashMap<>();
        for (CatalogItem item : items) {
            CatalogItem previous = index.putIfAbsent(item.id(), item);
            if (previous != null) {
                throw new IllegalStateException("Duplicate catalog item ID: " + item.id());
            }
        }
        return index;
    }
}

