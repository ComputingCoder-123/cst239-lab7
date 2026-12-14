package edu.gcu.cst239.kabwe.elijah.lab7;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Provides fresh mutable sample fixtures of catalog items and sales.
 */
public final class SampleData {
    private SampleData() {
    }

    public static List<CatalogItem> items() {
        return new ArrayList<>(List.of(
                new CatalogItem(1, "Keyboard", "Accessories", new BigDecimal("45.00"), 12),
                new CatalogItem(2, "Mouse", "Accessories", new BigDecimal("20.00"), 0),
                new CatalogItem(3, "Monitor", "Displays", new BigDecimal("180.00"), 5),
                new CatalogItem(4, "Cable", "Accessories", new BigDecimal("10.00"), 30),
                new CatalogItem(5, "Stand", "Furniture", new BigDecimal("60.00"), 3),
                new CatalogItem(6, "Desk", "Furniture", new BigDecimal("250.00"), 2),
                new CatalogItem(7, "Webcam", "Accessories", new BigDecimal("75.00"), 0)
        ));
    }

    public static List<Sale> sales() {
        return new ArrayList<>(List.of(
                new Sale(101, 1, 2, "Order ORD-1042 priority"),
                new Sale(102, 2, 3, "Order ORD-1043"),
                new Sale(103, 1, 1, "Return call about ORD-1042"),
                new Sale(104, 3, 1, "Order ORD-1044"),
                new Sale(105, 4, 5, "Order ORD-1045"),
                new Sale(106, 5, 2, "Order ORD-1046 priority"),
                new Sale(107, 2, 2, "Order ORD-1047"),
                new Sale(108, 4, 1, "No reference")
        ));
    }
}