package edu.gcu.cst239.kabwe.elijah.lab7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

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

    /**
     * Returns available (in-stock) item names in the specified category (case-insensitive),
     * ordered by descending stock and then ascending name.
     *
     * @param items catalog items
     * @param category target category name
     * @return matching item names
     */
    public static List<String> availableInCategory(List<CatalogItem> items, String category) {
        return items.stream()
                .filter(item -> item.stock() > 0)
                .filter(item -> item.category().equalsIgnoreCase(category))
                .sorted(Comparator
                        .comparingInt(CatalogItem::stock).reversed()
                        .thenComparing(CatalogItem::name))
                .map(CatalogItem::name)
                .toList();
    }

    /**
     * Finds the highest-priced item that currently has stock greater than zero.
     *
     * @param items catalog items
     * @return optional most expensive available item
     */
    public static Optional<CatalogItem> mostExpensiveAvailable(List<CatalogItem> items) {
        return items.stream()
                .filter(item -> item.stock() > 0)
                .max(Comparator.comparing(CatalogItem::unitPrice));
    }

    /**
     * Checks whether all catalog items have strictly positive unit prices.
     *
     * @param items catalog items
     * @return {@code true} if all prices are greater than zero (or list is empty)
     */
    public static boolean allPricesPositive(List<CatalogItem> items) {
        return items.stream()
                .allMatch(item -> item.unitPrice().compareTo(BigDecimal.ZERO) > 0);
    }

    /**
     * Checks whether at least one catalog item is out of stock.
     *
     * @param items catalog items
     * @return {@code true} if any item has zero stock
     */
    public static boolean hasOutOfStockItem(List<CatalogItem> items) {
        return items.stream()
                .anyMatch(item -> item.stock() == 0);
    }

    /**
     * Computes total units sold across all sales records.
     *
     * @param sales recorded sales
     * @return total units sold
     */
    public static int totalUnitsSold(List<Sale> sales) {
        return sales.stream()
                .mapToInt(Sale::units)
                .sum();
    }

    /**
     * Computes total inventory value as the sum of unit price times stock across items.
     *
     * @param items catalog items
     * @return total inventory value
     */
    public static BigDecimal inventoryValue(List<CatalogItem> items) {
        return items.stream()
                .map(item -> item.unitPrice().multiply(BigDecimal.valueOf(item.stock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Computes the average unit price of available (in-stock) items.
     *
     * @param items catalog items
     * @return optional average unit price
     */
    public static OptionalDouble averageAvailableUnitPrice(List<CatalogItem> items) {
        return items.stream()
                .filter(item -> item.stock() > 0)
                .mapToDouble(item -> item.unitPrice().doubleValue())
                .average();
    }

    /**
     * Counts catalog items per category in a category-sorted map.
     *
     * @param items catalog items
     * @return map of category name to item count
     */
    public static Map<String, Long> itemCountByCategory(List<CatalogItem> items) {
        return items.stream()
                .collect(Collectors.groupingBy(
                        CatalogItem::category,
                        TreeMap::new,
                        Collectors.counting()));
    }

    /**
     * Indexes catalog items by ID using a Stream collector, rejecting duplicate IDs.
     *
     * @param items catalog items
     * @return map keyed by item ID
     * @throws IllegalStateException if duplicate item IDs are present
     */
    public static Map<Integer, CatalogItem> indexById(List<CatalogItem> items) {
        return items.stream()
                .collect(Collectors.toMap(
                        CatalogItem::id,
                        Function.identity(),
                        (existing, duplicate) -> {
                            throw new IllegalStateException("Duplicate catalog item ID: " + existing.id());
                        }));
    }

    /**
     * Aggregates total units sold per catalog item ID.
     *
     * @param sales recorded sales
     * @return map of item ID to total units sold
     */
    public static Map<Integer, Integer> unitsSoldByItemId(List<Sale> sales) {
        return sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::itemId,
                        Collectors.summingInt(Sale::units)));
    }

    /**
     * Returns names of catalog items that never appear in any sale, sorted alphabetically.
     *
     * @param items catalog items
     * @param sales recorded sales
     * @return alphabetically sorted unsold item names
     */
    public static List<String> unsoldItemNames(List<CatalogItem> items, List<Sale> sales) {
        Set<Integer> soldItemIds = sales.stream()
                .map(Sale::itemId)
                .collect(Collectors.toSet());

        return items.stream()
                .filter(item -> !soldItemIds.contains(item.id()))
                .map(CatalogItem::name)
                .sorted()
                .toList();
    }
}

