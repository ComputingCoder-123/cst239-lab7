package edu.gcu.cst239.kabwe.elijah.lab7;

import java.util.List;
import java.util.Map;

/**
 * Driver class demonstrating Part 1 collection behavior.
 */
public class CollectionsDriver {
    /**
     * Runs Part 1 collection demonstrations.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Tutorial.demonstrateForwardingList();
        demonstrateDuplicateRejection();
        demonstrateStudentWork();
    }

    /**
     * Demonstrates catalog sorting and ID indexing.
     */
    public static void demonstrateStudentWork() {
        List<CatalogItem> items = SampleData.items();

        System.out.println("Ordered catalog items:");
        for (CatalogItem item : StudentWork.orderedByCategoryPriceAndId(items)) {
            System.out.println(item.id() + ": " + item.name());
        }

        Map<Integer, CatalogItem> index = StudentWork.indexByIdUsingLoop(items);
        System.out.println("Catalog items indexed by ID:");
        for (CatalogItem item : items) {
            System.out.println(item.id() + " -> " + index.get(item.id()).name());
        }
    }

    /**
     * Demonstrates duplicate rejection and size tracking in {@link StudentSet}.
     */
    public static void demonstrateDuplicateRejection() {
        StudentSet<String> set = new StudentSet<>();
        System.out.println(set.add("Ada"));
        System.out.println(set.add("Ada"));
        System.out.println(set.size());
    }
}
