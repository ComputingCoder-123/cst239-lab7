package edu.gcu.cst239.kabwe.elijah.lab7;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Contains worked demonstration methods for collection and Stream concepts.
 */
public final class Tutorial {
    private Tutorial() {
    }

    /**
     * Demonstrates inherited {@link java.util.AbstractList} behavior over {@link ForwardingList}.
     */
    public static void demonstrateForwardingList() {
        List<String> names = new ForwardingList<>();
        names.add("Ada");
        names.add("Grace");
        names.add("Ada");
        names.add(1, "James");
        System.out.println("After additions: " + names);

        System.out.println("Contains Grace? " + names.contains("Grace"));
        System.out.println("First Ada: " + names.indexOf("Ada"));
        System.out.println("Last Ada: " + names.lastIndexOf("Ada"));

        boolean removed = names.remove("Ada");
        System.out.println("Removed Ada? " + removed);
        System.out.println("After removal: " + names);

        String previous = names.set(1, "Linus");
        System.out.println("Replaced " + previous + ": " + names);

        names.clear();
        System.out.println("After clear: size " + names.size());
    }

    /**
     * Demonstrates filtering, sorting, mapping, limiting, and collecting to a list.
     */
    public static void demonstrateBasicPipeline() {
        List<String> names = SampleData.items().stream()
                .filter(item -> item.stock() > 0)
                .sorted(Comparator
                        .comparing(CatalogItem::unitPrice)
                        .thenComparingInt(CatalogItem::id))
                .map(CatalogItem::name)
                .limit(3)
                .toList();
        System.out.println(names);
    }

    /**
     * Demonstrates {@link Optional} results and short-circuit matching operations.
     */
    public static void demonstrateOptional() {
        Optional<CatalogItem> result = SampleData.items().stream()
                .filter(item -> item.stock() > 0)
                .max(Comparator.comparing(CatalogItem::unitPrice));
        result.ifPresent(item ->
                System.out.println("Highest available price: " + item.name()));

        boolean anyOutOfStock = SampleData.items().stream()
                .anyMatch(item -> item.stock() == 0);
        System.out.println(anyOutOfStock);
    }

    /**
     * Demonstrates numeric reduction and {@link BigDecimal} accumulation.
     */
    public static void demonstrateReduction() {
        int unitsSold = SampleData.sales().stream()
                .mapToInt(Sale::units)
                .sum();

        BigDecimal inventoryValue = SampleData.items().stream()
                .map(item -> item.unitPrice()
                        .multiply(BigDecimal.valueOf(item.stock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println(unitsSold);
        System.out.println(inventoryValue);
    }

    /**
     * Demonstrates grouping with a sorted map supplier and indexing by unique ID.
     */
    public static void demonstrateGrouping() {
        Map<String, Integer> stockByCategory = SampleData.items().stream()
                .collect(Collectors.groupingBy(
                        CatalogItem::category,
                        TreeMap::new,
                        Collectors.summingInt(CatalogItem::stock)));

        Map<Integer, CatalogItem> byId = SampleData.items().stream()
                .collect(Collectors.toMap(
                        CatalogItem::id,
                        Function.identity()));

        System.out.println(stockByCategory);
        System.out.println(byId.get(3).name());
    }

    /**
     * Computes total revenue using current catalog prices and sale unit counts.
     *
     * @param items catalog items
     * @param sales recorded sales
     * @return total revenue at current item prices
     * @throws IllegalArgumentException if a sale references an unknown catalog item ID
     */
    public static BigDecimal currentPriceRevenue(List<CatalogItem> items, List<Sale> sales) {
        Map<Integer, CatalogItem> byId = items.stream()
                .collect(Collectors.toMap(
                        CatalogItem::id,
                        Function.identity()));

        return sales.stream()
                .map(sale -> {
                    CatalogItem item = byId.get(sale.itemId());
                    if (item == null) {
                        throw new IllegalArgumentException("Unknown item ID " + sale.itemId());
                    }
                    return item.unitPrice().multiply(BigDecimal.valueOf(sale.units()));
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
