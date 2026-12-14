package edu.gcu.cst239.kabwe.elijah.lab7;

import java.util.List;

/**
 * Driver class demonstrating Part 2 Stream pipelines and catalog queries.
 */
public class StreamsDriver {
    /**
     * Runs Part 2 Stream demonstrations and prints results.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        List<CatalogItem> items = SampleData.items();
        List<Sale> sales = SampleData.sales();

        Tutorial.demonstrateBasicPipeline();
        Tutorial.demonstrateOptional();
        Tutorial.demonstrateReduction();
        Tutorial.demonstrateGrouping();

        System.out.println("Available Accessories: " + StudentWork.availableInCategory(items, "accessories"));
        System.out.println("Most expensive available: " + StudentWork.mostExpensiveAvailable(items));
        System.out.println("Total units sold: " + StudentWork.totalUnitsSold(sales));
        System.out.println("Inventory value: " + StudentWork.inventoryValue(items));
        System.out.println("Item count by category: " + StudentWork.itemCountByCategory(items));
        System.out.println("Unsold items: " + StudentWork.unsoldItemNames(items, sales));
        System.out.println("Current-price revenue: " + Tutorial.currentPriceRevenue(items, sales));
    }
}
